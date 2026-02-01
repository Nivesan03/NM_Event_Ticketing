package com.ticketing.gateway.config;

import com.ticketing.gateway.filter.AuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Autowired
    private AuthenticationFilter authenticationFilter;

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // User Service Routes
                .route("user-service", r -> r
                        .path("/api/users/**")
                        .filters(f -> f.filter(authenticationFilter))
                        .uri("lb://user-service"))

                // Event Service Routes
                .route("event-service", r -> r
                        .path("/api/events/**")
                        .filters(f -> f.filter(authenticationFilter))
                        .uri("lb://event-service"))

                // Booking Service Routes
                .route("booking-service", r -> r
                        .path("/api/bookings/**")
                        .filters(f -> f.filter(authenticationFilter))
                        .uri("lb://booking-service"))

                // Payment Service Routes
                .route("payment-service", r -> r
                        .path("/api/payments/**")
                        .filters(f -> f.filter(authenticationFilter))
                        .uri("lb://payment-service"))

                .build();
    }
}

