package com.ncu.event.apigateway.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;  
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class AuthGlobalFilter implements GlobalFilter, Ordered {

    private final WebClient.Builder webClientBuilder;
    private final AuthHeaderFactory _AuthFactory;

    @Autowired
    public AuthGlobalFilter(WebClient.Builder webClientBuilder, AuthHeaderFactory authFactory) {
        this.webClientBuilder = webClientBuilder;
        this._AuthFactory = authFactory;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getPath().toString();

        // skip /auth/** endpoints and actuator
        if (path.startsWith("/auth/") || path.startsWith("/actuator/") || path.startsWith("/eureka/")) {
            return chain.filter(exchange);
        }

        Route route = exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR);
        String routeId = (route != null) ? route.getId() : "unknown";
        
        // Fallback route detection based on path
        if ("unknown".equals(routeId)) {
            if (path.startsWith("/courses/")) {
                routeId = "courseservice";
            } else if (path.startsWith("/enrollments/")) {
                routeId = "enrollmentservice";
            } else if (path.startsWith("/students/")) {
                routeId = "studentservice";
            }
        }

        ServerHttpRequest mutatedRequest = exchange.getRequest()
            .mutate()
            .header(HttpHeaders.AUTHORIZATION, _AuthFactory.BuildAuthHeader(routeId))
            .header("X-API-GATEWAY-SECRET", _AuthFactory.getSharedSecret())
            .build();
        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    @Override
    public int getOrder() {
        return -1;
    }
}