package com.api_gateway_educationcrm.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.ServerAuthenticationEntryPoint;
import org.springframework.security.web.server.authorization.ServerAccessDeniedHandler;

import reactor.core.publisher.Mono;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
		return http
	            .csrf(ServerHttpSecurity.CsrfSpec::disable)
	            .authorizeExchange(auth -> auth
	                .pathMatchers(
	                    "/actuator/health",
	                    "/actuator/health/**"
	                ).permitAll()
	                .pathMatchers("/actuator/prometheus")
	                    .hasAuthority("SCOPE_metrics.read")
	                .pathMatchers("/api/**")
	                    .authenticated()
	                .anyExchange().denyAll()
	            )
	            .oauth2ResourceServer(oauth -> oauth
	                .jwt(jwt -> {})
	                .authenticationEntryPoint(
	                    authenticationEntryPoint()
	                )
	            )
	            .exceptionHandling(ex -> ex
	                .authenticationEntryPoint(
	                    authenticationEntryPoint()
	                )
	                .accessDeniedHandler(
	                    accessDeniedHandler()
	                )
	            )
	            .build();
	    }

	    private ServerAuthenticationEntryPoint
	        authenticationEntryPoint() {

	        return (exchange, exception) -> {
	            var response = exchange.getResponse();

	            response.setStatusCode(
	                HttpStatus.UNAUTHORIZED
	            );
	            response.getHeaders().setContentType(
	                MediaType.APPLICATION_JSON
	            );

	            byte[] bytes = (
	                "{\"status\":401," +
	                "\"message\":\"Authentication required\"}"
	            ).getBytes(
	                java.nio.charset.StandardCharsets.UTF_8
	            );

	            return response.writeWith(Mono.just(
	                response.bufferFactory().wrap(bytes)
	            ));
	        };
	    }

	    private ServerAccessDeniedHandler
	        accessDeniedHandler() {

	        return (exchange, exception) -> {
	            var response = exchange.getResponse();

	            response.setStatusCode(
	                HttpStatus.FORBIDDEN
	            );
	            response.getHeaders().setContentType(
	                MediaType.APPLICATION_JSON
	            );

	            byte[] bytes = (
	                "{\"status\":403," +
	                "\"message\":\"Access denied\"}"
	            ).getBytes(
	                java.nio.charset.StandardCharsets.UTF_8
	            );

	            return response.writeWith(Mono.just(
	                response.bufferFactory().wrap(bytes)
	            ));
	        };
	    }
	}