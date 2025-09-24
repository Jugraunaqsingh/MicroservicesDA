package com.healthcare.apigateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class FallbackController {

    @GetMapping("/fallback/patient")
    public Mono<Map<String, String>> patientFallback() {
        return Mono.just(Map.of(
                "status", "error",
                "message", "Patient service is currently unavailable"));
    }

    @GetMapping("/fallback/appointment")
    public Mono<Map<String, String>> appointmentFallback() {
        return Mono.just(Map.of(
                "status", "error",
                "message", "Appointment service is currently unavailable"));
    }

    @GetMapping("/health")
    public Mono<Map<String, String>> health() {
        return Mono.just(Map.of(
                "status", "healthy",
                "service", "API Gateway",
                "timestamp", String.valueOf(System.currentTimeMillis())));
    }
}