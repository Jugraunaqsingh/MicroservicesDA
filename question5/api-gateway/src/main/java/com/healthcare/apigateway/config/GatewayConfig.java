package com.healthcare.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

        @Bean
        public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
                return builder.routes()
                                // Patient Service Routes
                                .route("patient-service", r -> r.path("/api/patients/**")
                                                .filters(f -> f.addResponseHeader("Access-Control-Allow-Origin", "*")
                                                                .addResponseHeader("Access-Control-Allow-Methods",
                                                                                "GET,POST,PUT,DELETE,OPTIONS")
                                                                .addResponseHeader("Access-Control-Allow-Headers", "*"))
                                                .uri("http://localhost:8081"))

                                // Appointment Service Routes
                                .route("appointment-service", r -> r.path("/api/appointments/**")
                                                .filters(f -> f.addResponseHeader("Access-Control-Allow-Origin", "*")
                                                                .addResponseHeader("Access-Control-Allow-Methods",
                                                                                "GET,POST,PUT,DELETE,OPTIONS")
                                                                .addResponseHeader("Access-Control-Allow-Headers", "*"))
                                                .uri("http://localhost:8082"))

                                .build();
        }
}
