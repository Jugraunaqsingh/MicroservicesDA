package com.order.commandservice.service;

import com.order.commandservice.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class QuerySyncService {

    private static final Logger logger = LoggerFactory.getLogger(QuerySyncService.class);

    @Value("${order.query.service.url:http://localhost:8082}")
    private String queryServiceUrl;

    private final RestTemplate restTemplate;

    public QuerySyncService() {
        this.restTemplate = new RestTemplate();
    }

    public void syncOrderToQueryService(Order order) {
        try {
            logger.info("Syncing order {} to query service", order.getId());

            Map<String, Object> orderData = new HashMap<>();
            orderData.put("id", order.getId());
            orderData.put("customerName", order.getCustomerName());
            orderData.put("productName", order.getProductName());
            orderData.put("quantity", order.getQuantity());
            orderData.put("price", order.getPrice());
            orderData.put("totalAmount", order.getTotalAmount());
            orderData.put("status", order.getStatus().toString());
            orderData.put("createdAt", order.getCreatedAt().toString());
            orderData.put("updatedAt",
                    order.getUpdatedAt() != null ? order.getUpdatedAt().toString() : order.getCreatedAt().toString());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(orderData, headers);

            String syncUrl = queryServiceUrl + "/api/sync/orders";
            ResponseEntity<Map> response = restTemplate.postForEntity(syncUrl, request, Map.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                logger.info("Successfully synced order {} to query service", order.getId());
            } else {
                logger.warn("Failed to sync order {} to query service. Status: {}", order.getId(),
                        response.getStatusCode());
            }

        } catch (Exception e) {
            logger.error("Error syncing order {} to query service: {}", order.getId(), e.getMessage());
            // Don't throw exception to avoid breaking the main command operation
        }
    }
}
