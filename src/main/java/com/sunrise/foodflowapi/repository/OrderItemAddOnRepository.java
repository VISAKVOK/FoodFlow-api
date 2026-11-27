package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.OrderItemAddOns;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderItemAddOnRepository
        extends JpaRepository<OrderItemAddOns, Long> {

    List<OrderItemAddOns> findByOrderItems_Order_OrderIdAndOrderItems_OrderItemId(
            Long orderId,
            Long orderItemId
    );

    Optional<OrderItemAddOns>
    findByOrderItems_Order_OrderIdAndOrderItems_OrderItemIdAndOrderItemAddOnId(
            Long orderId,
            Long orderItemId,
            Long orderItemAddOnId
    );
}