package com.banking.apigateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/account")
    @PostMapping("/account")
    public ResponseEntity<Map<String, Object>> accountServiceFallback() {
        Map<String, Object> response = new HashMap<>();
        response.put("error", "Account Service is currently unavailable");
        response.put("message", "Please try again later");
        response.put("service", "account-service");
        response.put("status", "FALLBACK");

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }

    @GetMapping("/transaction")
    @PostMapping("/transaction")
    public ResponseEntity<Map<String, Object>> transactionServiceFallback() {
        Map<String, Object> response = new HashMap<>();
        response.put("error", "Transaction Service is currently unavailable");
        response.put("message", "Please try again later");
        response.put("service", "transaction-service");
        response.put("status", "FALLBACK");

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("API Gateway is healthy");
    }
}
