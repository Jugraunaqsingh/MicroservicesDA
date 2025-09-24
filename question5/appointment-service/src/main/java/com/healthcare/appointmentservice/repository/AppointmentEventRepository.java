package com.healthcare.appointmentservice.repository;

import com.healthcare.appointmentservice.model.AppointmentEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentEventRepository extends JpaRepository<AppointmentEvent, Long> {
    List<AppointmentEvent> findByAggregateIdOrderByVersionAsc(String aggregateId);

    List<AppointmentEvent> findAllByOrderByTimestampDesc();

    Long countByAggregateId(String aggregateId);
}
