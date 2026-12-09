package com.api_gateway_educationcrm.filter;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.ConsumptionProbe;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Component
public class RateLimitFilter
        implements GlobalFilter, Ordered {

    private final Cache<String, Bucket> buckets =
        Caffeine.newBuilder()
            .expireAfterAccess(Duration.ofHours(2))
            .maximumSize(100_000)
            .build();

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        if (!exchange.getRequest().getPath()
                .value().startsWith("/api/")) {
            return chain.filter(exchange);
        }

        return exchange.getPrincipal()
            .cast(JwtAuthenticationToken.class)
            .flatMap(authentication -> {

            	String userId = authentication
            		    .getToken()
            		    .getSubject();

                if (userId == null ||
                    userId.isBlank()) {
                    return reject(
                        exchange,
                        HttpStatus.FORBIDDEN
                    );
                }

                Bucket bucket = buckets.get(
                    userId,
                    key -> createBucket()
                );

                ConsumptionProbe probe =
                    bucket.tryConsumeAndReturnRemaining(1);

                if (probe.isConsumed()) {
                    exchange.getResponse()
                        .getHeaders()
                        .set("X-Rate-Limit-Remaining",
                            String.valueOf(
                                probe.getRemainingTokens()
                            ));

                    return chain.filter(exchange);
                }

                long retryAfter = Math.max(
                    1,
                    (long) Math.ceil(
                        probe.getNanosToWaitForRefill()
                        / 1_000_000_000.0
                    )
                );

                exchange.getResponse()
                    .getHeaders()
                    .set("Retry-After",
                        String.valueOf(retryAfter));

                return reject(
                    exchange,
                    HttpStatus.TOO_MANY_REQUESTS
                );
            });
    }

    private Bucket createBucket() {

        Bandwidth limit = Bandwidth.builder()
            .capacity(10)
            .refillIntervally(
                10, Duration.ofMinutes(1)
            )
            .build();

        return Bucket.builder()
            .addLimit(limit)
            .build();
    }

    private Mono<Void> reject(
            ServerWebExchange exchange,
            HttpStatus status) {

        exchange.getResponse()
            .setStatusCode(status);

        return exchange.getResponse()
            .setComplete();
    }

    @Override
    public int getOrder() {
        return -10;
    }
}
