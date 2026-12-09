package com.api_gateway_educationcrm.loadbalancer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

@Component
public class HealthyInstanceRegistry {

    private final ReactiveDiscoveryClient discovery;
    private final WebClient client;
    private final Duration timeout;

    public HealthyInstanceRegistry(
            ReactiveDiscoveryClient discovery,
            WebClient.Builder builder,
            @Value("${gateway.health.timeout-ms:2000}")
            long timeoutMs) {

        this.discovery = discovery;
        this.client = builder.build();
        this.timeout = Duration.ofMillis(timeoutMs);
    }

    public Mono<List<ServiceInstance>> healthyInstances(
            String serviceId) {

        return discovery.getInstances(serviceId)
            .flatMap(instance ->
                isHealthy(instance)
                    .filter(Boolean::booleanValue)
                    .map(healthy -> instance)
            )
            .collectList();
    }

    private Mono<Boolean> isHealthy(
            ServiceInstance instance) {

        String healthUrl = instance.getUri()
            + "/actuator/health";

        return client.get()
            .uri(healthUrl)
            .exchangeToMono(response ->
                response.releaseBody()
                    .thenReturn(
                        response.statusCode().is2xxSuccessful()
                    )
            )
            .timeout(timeout)
            .onErrorReturn(false);
    }
}