package com.fooddelivery.restaurant.repository;

import com.fooddelivery.restaurant.model.RestaurantEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantEventRepository extends JpaRepository<RestaurantEvent, Long> {
    List<RestaurantEvent> findByAggregateIdOrderByEventVersionAsc(String aggregateId);
    List<RestaurantEvent> findByAggregateIdAndEventVersionGreaterThanOrderByEventVersionAsc(String aggregateId, Long eventVersion);
    List<RestaurantEvent> findByEventTypeOrderByTimestampDesc(String eventType);
    List<RestaurantEvent> findByCorrelationIdOrderByTimestampAsc(String correlationId);
}
