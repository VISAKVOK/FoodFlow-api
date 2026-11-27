package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItems, Long> {

    Optional<OrderItems> findByOrderItemIdAndOrderOrderId(Long orderItemId, Long orderOrderId);

}
