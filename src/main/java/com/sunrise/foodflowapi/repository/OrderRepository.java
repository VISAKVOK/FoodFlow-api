package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {


}

