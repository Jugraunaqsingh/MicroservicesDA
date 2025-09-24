package com.fooddelivery.order.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fooddelivery.order.model.Order;
import com.fooddelivery.order.model.SagaTransaction;
import com.fooddelivery.order.repository.SagaTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@Transactional
@EnableAsync
public class SimpleSagaOrchestrator {

    @Autowired
    public SagaTransactionRepository sagaRepository;

    @Autowired
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    private final RestTemplate restTemplate = new RestTemplate();

    public void startOrderSaga(Order order) {
        String sagaId = UUID.randomUUID().toString();
        SagaTransaction saga = new SagaTransaction(sagaId, order.getId(), order.getCorrelationId());
        saga = sagaRepository.save(saga);

        System.out.println("🚀 Starting Saga: " + sagaId + " for Order: " + order.getId());

        // Start the saga with order validation
        validateOrder(saga, order);
    }

    private void validateOrder(SagaTransaction saga, Order order) {
        try {
            // Validate order details
            if (order.getOrderItems().isEmpty()) {
                throw new RuntimeException("Order has no items");
            }

            // Update saga status
            saga.setCurrentStep(SagaTransaction.SagaStep.RESERVE_RESTAURANT);
            saga.setStatus(SagaTransaction.SagaStatus.IN_PROGRESS);
            sagaRepository.save(saga);

            System.out.println("✅ Order validated for saga: " + saga.getSagaId());

            // Move to next step asynchronously
            reserveRestaurantAsync(saga, order);

        } catch (Exception e) {
            handleSagaFailure(saga, "Order validation failed: " + e.getMessage());
        }
    }

    @Async
    public CompletableFuture<Void> reserveRestaurantAsync(SagaTransaction saga, Order order) {
        try {
            Thread.sleep(2000); // Simulate processing time

            saga.setCurrentStep(SagaTransaction.SagaStep.ASSIGN_DELIVERY);
            sagaRepository.save(saga);

            System.out.println("🍽️ Restaurant reserved for saga: " + saga.getSagaId());

            // Move to next step
            assignDeliveryAsync(saga, order);

        } catch (Exception e) {
            handleSagaFailure(saga, "Restaurant reservation failed: " + e.getMessage());
        }

        return CompletableFuture.completedFuture(null);
    }

    @Async
    public CompletableFuture<Void> assignDeliveryAsync(SagaTransaction saga, Order order) {
        try {
            Thread.sleep(2000); // Simulate processing time

            // Try to assign delivery via HTTP call to delivery service
            Map<String, Object> deliveryRequest = new HashMap<>();
            deliveryRequest.put("orderId", order.getId());
            deliveryRequest.put("deliveryAddress", order.getDeliveryAddress());
            deliveryRequest.put("correlationId", order.getCorrelationId());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(deliveryRequest, headers);

            try {
                ResponseEntity<String> response = restTemplate.postForEntity(
                        "http://localhost:8083/api/deliveries/assign",
                        request,
                        String.class);

                if (response.getStatusCode().is2xxSuccessful()) {
                    saga.setCurrentStep(SagaTransaction.SagaStep.PROCESS_PAYMENT);
                    sagaRepository.save(saga);

                    System.out.println("🚚 Delivery assigned for saga: " + saga.getSagaId());

                    // Move to next step
                    processPaymentAsync(saga, order);
                } else {
                    throw new RuntimeException("Delivery service returned error");
                }

            } catch (Exception e) {
                System.out.println(
                        "⚠️ Delivery service not available, simulating assignment for saga: " + saga.getSagaId());

                saga.setCurrentStep(SagaTransaction.SagaStep.PROCESS_PAYMENT);
                sagaRepository.save(saga);

                // Continue with payment
                processPaymentAsync(saga, order);
            }

        } catch (Exception e) {
            handleSagaFailure(saga, "Delivery assignment failed: " + e.getMessage());
        }

        return CompletableFuture.completedFuture(null);
    }

    @Async
    public CompletableFuture<Void> processPaymentAsync(SagaTransaction saga, Order order) {
        try {
            Thread.sleep(3000); // Simulate payment processing time

            saga.setCurrentStep(SagaTransaction.SagaStep.CONFIRM_ORDER);
            sagaRepository.save(saga);

            System.out.println("💳 Payment processed for saga: " + saga.getSagaId());

            // Complete the saga
            completeSaga(saga, order);

        } catch (Exception e) {
            handleSagaFailure(saga, "Payment processing failed: " + e.getMessage());
        }

        return CompletableFuture.completedFuture(null);
    }

    private void completeSaga(SagaTransaction saga, Order order) {
        try {
            // Confirm the order
            order.setStatus(Order.OrderStatus.CONFIRMED);
            orderService.updateOrder(order);

            // Complete the saga
            saga.setCurrentStep(SagaTransaction.SagaStep.COMPLETED);
            saga.setStatus(SagaTransaction.SagaStatus.COMPLETED);
            sagaRepository.save(saga);

            System.out.println("🎉 Saga completed successfully: " + saga.getSagaId());
            System.out.println("✅ Order " + order.getId() + " confirmed and ready!");

        } catch (Exception e) {
            handleSagaFailure(saga, "Order confirmation failed: " + e.getMessage());
        }
    }

    public void handleSagaFailure(SagaTransaction saga, String errorMessage) {
        saga.setStatus(SagaTransaction.SagaStatus.FAILED);
        saga.setErrorMessage(errorMessage);
        sagaRepository.save(saga);

        System.err.println("❌ Saga failed: " + saga.getSagaId() + " - " + errorMessage);

        // Update order status
        Order order = orderService.getOrderById(saga.getOrderId()).orElse(null);
        if (order != null) {
            order.setStatus(Order.OrderStatus.FAILED);
            orderService.updateOrder(order);
        }

        // In a real system, you'd start compensation here
        System.out.println("🔄 Compensation logic would run here for saga: " + saga.getSagaId());
    }
}
