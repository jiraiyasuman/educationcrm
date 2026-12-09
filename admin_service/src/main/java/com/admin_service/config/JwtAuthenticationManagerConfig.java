package com.admin_service.config;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import com.nimbusds.jwt.JWTParser;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationManagerResolver;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.oauth2.server.resource.authentication.*;
import org.springframework.security.oauth2.server.resource.web.DefaultBearerTokenResolver;
@Configuration
public class JwtAuthenticationManagerConfig {

	 @Bean
	    public AuthenticationManagerResolver<HttpServletRequest>
	            authenticationManagerResolver(

	        @Qualifier("applicationJwtDecoder")
	        JwtDecoder applicationDecoder,

	        @Qualifier("keycloakJwtDecoder")
	        JwtDecoder keycloakDecoder,

	        @Value("${app.jwt.issuer}")
	        String applicationIssuer,

	        @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
	        String keycloakIssuer) {

	        JwtAuthenticationProvider applicationProvider =
	            new JwtAuthenticationProvider(applicationDecoder);

	        applicationProvider.setJwtAuthenticationConverter(
	            applicationConverter()
	        );

	        JwtAuthenticationProvider keycloakProvider =
	            new JwtAuthenticationProvider(keycloakDecoder);

	        keycloakProvider.setJwtAuthenticationConverter(
	            keycloakConverter()
	        );

	        AuthenticationManager applicationManager =
	            applicationProvider::authenticate;

	        AuthenticationManager keycloakManager =
	            keycloakProvider::authenticate;

	        DefaultBearerTokenResolver tokenResolver =
	            new DefaultBearerTokenResolver();

	        return request -> {

	            String token = tokenResolver.resolve(request);

	            if (token == null) {
	                throw new InvalidBearerTokenException(
	                    "Bearer token is missing"
	                );
	            }

	            try {

	                String issuer = JWTParser.parse(token)
	                    .getJWTClaimsSet()
	                    .getIssuer();

	                if (applicationIssuer.equals(issuer)) {
	                    return applicationManager;
	                }

	                if (keycloakIssuer.equals(issuer)) {
	                    return keycloakManager;
	                }

	                throw new InvalidBearerTokenException(
	                    "Untrusted token issuer"
	                );

	            } catch (ParseException exception) {

	                throw new InvalidBearerTokenException(
	                    "Malformed JWT",
	                    exception
	                );
	            }
	        };
	    }

	    private JwtAuthenticationConverter applicationConverter() {

	        JwtAuthenticationConverter converter =
	            new JwtAuthenticationConverter();

	        converter.setJwtGrantedAuthoritiesConverter(jwt -> {

	            List<GrantedAuthority> authorities =
	                new ArrayList<>();

	            List<String> roles =
	                jwt.getClaimAsStringList("roles");

	            authorities.add(
	                new SimpleGrantedAuthority("TOKEN_USER")
	            );

	            if (roles != null) {

	                roles.forEach(role -> {

	                    // Reserve service roles for Keycloak
	                    if (List.of("ROLE_USER", "ROLE_ADMIN").contains(role)) {

	                        authorities.add(
	                            new SimpleGrantedAuthority(role)
	                        );
	                    }
	                });
	            }

	            return authorities;
	        });

	        return converter;
	    }

	    private JwtAuthenticationConverter keycloakConverter() {

	        JwtAuthenticationConverter converter =
	            new JwtAuthenticationConverter();

	        converter.setJwtGrantedAuthoritiesConverter(jwt -> {

	            List<GrantedAuthority> authorities =
	                new ArrayList<>();

	            Map<String, Object> realmAccess =
	                jwt.getClaimAsMap("realm_access");

	            String clientId = jwt.getClaimAsString("azp");

	            if (realmAccess != null
	                    && realmAccess.get("roles")
	                        instanceof Collection<?> roles) {

	                if ("admin-service".equals(clientId)
	                        && roles.contains("SERVICE_ADMIN")) {

	                    authorities.add(
	                        new SimpleGrantedAuthority(
	                            "ROLE_SERVICE_ADMIN"
	                        )
	                    );
	                }

	                if ("user-service".equals(clientId)
	                        && roles.contains("SERVICE_USER")) {

	                    authorities.add(
	                        new SimpleGrantedAuthority(
	                            "ROLE_SERVICE_USER"
	                        )
	                    );
	                }
	            }

	            return authorities;
	        });

	        return converter;
	    }
	
}
