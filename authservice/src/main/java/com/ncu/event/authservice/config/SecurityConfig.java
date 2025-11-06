package com.ncu.event.authservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authorization.AuthorizationDecision;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Value("${downstream.secret.header.name:X-Internal-Secret}")
    private String secretHeaderName;

    @Value("${downstream.secret.header.value:super-secret}")
    private String secretHeaderValue;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // Allow all auth endpoints
                .requestMatchers("/auth/**").permitAll()
                .requestMatchers("/actuator/**").permitAll()

                // Secure all other endpoints with internal secret header
                .anyRequest().access((authentication, context) -> {
                    var request = context.getRequest();
                    String headerVal = request.getHeader(secretHeaderName);
                    boolean authorized = secretHeaderValue.equals(headerVal);
                    return new AuthorizationDecision(authorized);
                })
            );

        return http.build();
    }
}