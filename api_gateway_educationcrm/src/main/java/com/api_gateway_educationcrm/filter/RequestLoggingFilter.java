package com.api_gateway_educationcrm.filter;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.concurrent.TimeUnit;

@Component
public class RequestLoggingFilter
        implements GlobalFilter, Ordered {

    private static final Logger log =
        LoggerFactory.getLogger(
            RequestLoggingFilter.class
        );

    private final MeterRegistry registry;

    public RequestLoggingFilter(MeterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        long start = System.nanoTime();

        return chain.filter(exchange)
            .doFinally(signal -> {

                long duration =
                    System.nanoTime() - start;

                String status = exchange.getResponse()
                    .getStatusCode() == null
                        ? "UNKNOWN"
                        : exchange.getResponse()
                            .getStatusCode()
                            .toString();

                String route = exchange.getAttribute(
                    "selectedBackend"
                );

                if (route == null) {
                    route = "unselected";
                }

                log.info(
                    "method={} path={} status={} backend={} durationMs={}",
                    exchange.getRequest().getMethod(),
                    exchange.getRequest().getPath(),
                    status,
                    route,
                    TimeUnit.NANOSECONDS.toMillis(duration)
                );

                Timer.builder("gateway.request.duration")
                    .tag("status", status)
                    .tag("method", exchange.getRequest()
                        .getMethod().name())
                    .register(registry)
                    .record(duration, TimeUnit.NANOSECONDS);
            });
    }

    @Override
    public int getOrder() {
        return -20;
    }
}
