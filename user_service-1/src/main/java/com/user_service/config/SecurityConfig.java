package com.user_service.config;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration @EnableMethodSecurity
public class SecurityConfig {
 @Bean public BCryptPasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean public AuthenticationManager authenticationManager(UserDetailsService users, BCryptPasswordEncoder encoder){
  var provider=new DaoAuthenticationProvider(users);
  provider.setPasswordEncoder(encoder);
  return new ProviderManager(provider);
 }
 @Bean public SecurityFilterChain filterChain(HttpSecurity http, AuthenticationManagerResolver<HttpServletRequest> resolver) throws Exception {
 return http.csrf(AbstractHttpConfigurer::disable).httpBasic(AbstractHttpConfigurer::disable)
 .formLogin(AbstractHttpConfigurer::disable).logout(AbstractHttpConfigurer::disable)
 .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
 .authorizeHttpRequests(a->a
 .requestMatchers(HttpMethod.POST,"/api/v1/user/**").permitAll()
 .requestMatchers(HttpMethod.GET,"/api/v1/user/**","/actuator/**").permitAll()
 .requestMatchers(HttpMethod.POST,"/api/v1/auth/logout").hasAuthority("TOKEN_USER")
 .requestMatchers("/api/v1/internal/**").hasRole("SERVICE_ADMIN")
 .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")
 .requestMatchers("/api/v1/user/**").hasAnyRole("USER","ADMIN")
 .anyRequest().denyAll())
 .oauth2ResourceServer(o->o.authenticationManagerResolver(resolver)).build();
 }
}
