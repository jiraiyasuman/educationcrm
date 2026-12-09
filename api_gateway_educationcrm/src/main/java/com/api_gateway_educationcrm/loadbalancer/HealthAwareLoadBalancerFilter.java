package com.api_gateway_educationcrm.loadbalancer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.GATEWAY_REQUEST_URL_ATTR;

@Component
public class HealthAwareLoadBalancerFilter
        implements GlobalFilter, Ordered {

    private final HealthyInstanceRegistry registry;

    private final ConcurrentHashMap<String, AtomicInteger>
        activeRequests = new ConcurrentHashMap<>();

    private final ConcurrentHashMap<String, AtomicLong>
        roundRobinCounters = new ConcurrentHashMap<>();

    private final LoadBalancingStrategy strategy;

    public HealthAwareLoadBalancerFilter(
            HealthyInstanceRegistry registry,
            @Value("${gateway.balancing.strategy:LEAST_CONNECTIONS}")
            LoadBalancingStrategy strategy) {

        this.registry = registry;
        this.strategy = strategy;
    }

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        URI requestUri = exchange.getAttribute(
            GATEWAY_REQUEST_URL_ATTR
        );

        if (requestUri == null ||
            !"lb".equalsIgnoreCase(
                requestUri.getScheme())) {

            return chain.filter(exchange);
        }

        String serviceId = requestUri.getHost();

        return registry.healthyInstances(serviceId)
            .flatMap(instances -> {

                if (instances.isEmpty()) {
                    return Mono.error(
                        new ResponseStatusException(
                            HttpStatus.SERVICE_UNAVAILABLE,
                            "No healthy instances for " + serviceId
                        )
                    );
                }

                ServiceInstance selected =
                    select(serviceId, instances);

                String key = instanceKey(selected);

                // Reserve one unit of in-flight load.
                activeRequests
                    .computeIfAbsent(
                        key, k -> new AtomicInteger()
                    )
                    .incrementAndGet();

                URI targetUri = URI.create(
                    selected.getUri().toString()
                    + requestUri.getRawPath()
                    + (requestUri.getRawQuery() == null
                        ? ""
                        : "?" + requestUri.getRawQuery())
                );

                exchange.getAttributes().put(
                    GATEWAY_REQUEST_URL_ATTR,
                    targetUri
                );

                exchange.getAttributes().put(
                    "selectedBackend",
                    key
                );

                return chain.filter(exchange)
                    .doFinally(signal -> {
                        activeRequests.get(key)
                            .decrementAndGet();
                    });
            });
    }

    private ServiceInstance select(
            String serviceId,
            List<ServiceInstance> instances) {

        List<ServiceInstance> sorted =
            instances.stream()
                .sorted(Comparator.comparing(
                    this::instanceKey
                ))
                .toList();

        if (strategy ==
                LoadBalancingStrategy.ROUND_ROBIN) {

            long index = roundRobinCounters
                .computeIfAbsent(
                    serviceId,
                    key -> new AtomicLong()
                )
                .getAndIncrement();

            return sorted.get(
                (int) Math.floorMod(
                    index, sorted.size()
                )
            );
        }

        // LEAST_CONNECTIONS
        return sorted.stream()
            .min(Comparator.comparingInt(
                instance -> activeRequests
                    .computeIfAbsent(
                        instanceKey(instance),
                        key -> new AtomicInteger()
                    )
                    .get()
            ))
            .orElseThrow();
    }

    private String instanceKey(
            ServiceInstance instance) {

        return instance.getServiceId()
            + ":" + instance.getHost()
            + ":" + instance.getPort();
    }

    @Override
    public int getOrder() {
        return 10149;
    }
}
