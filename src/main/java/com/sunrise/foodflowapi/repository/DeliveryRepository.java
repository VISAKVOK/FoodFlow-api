package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.Deliveries;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeliveryRepository extends JpaRepository<Deliveries, Long> {

    boolean existsByOrder_OrderId(Long orderOrderId);
}
