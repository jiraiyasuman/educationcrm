package com.api_gateway_educationcrm.loadbalancer;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Map;

@Component
@Order(-2)
public class GatewayExceptionHandler
        implements ErrorWebExceptionHandler {

    private static final Logger log =
        LoggerFactory.getLogger(
            GatewayExceptionHandler.class
        );

    private final ObjectMapper mapper;

    public GatewayExceptionHandler(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public Mono<Void> handle(
            ServerWebExchange exchange,
            Throwable exception) {

        if (exchange.getResponse().isCommitted()) {
            return Mono.error(exception);
        }

        HttpStatusCode status =
            exception instanceof ResponseStatusException rse
                ? rse.getStatusCode()
                : HttpStatus.BAD_GATEWAY;

        if (!(exception instanceof ResponseStatusException)) {
            log.error(
                "Gateway failure: path={}",
                exchange.getRequest().getPath(),
                exception
            );
        }

        exchange.getResponse().setStatusCode(status);
        exchange.getResponse().getHeaders()
            .setContentType(MediaType.APPLICATION_JSON);

        try {
            String message = switch (status.value()) {
                case 503 -> "No healthy backend available";
                case 504 -> "Backend request timed out";
                default -> "Gateway request failed";
            };

            byte[] bytes = mapper.writeValueAsBytes(
                Map.of(
                    "timestamp", Instant.now().toString(),
                    "status", status.value(),
                    "message", message,
                    "path", exchange.getRequest()
                        .getPath().value()
                )
            );

            return exchange.getResponse()
                .writeWith(Mono.just(
                    exchange.getResponse()
                        .bufferFactory().wrap(bytes)
                ));

        } catch (Exception error) {
            return Mono.error(error);
        }
    }
}