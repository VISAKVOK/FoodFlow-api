package com.sunrise.foodflowapi.dto;

import com.sunrise.foodflowapi.enums.OrderStatus;

import java.time.LocalDateTime;

public record OrderResponse (

        Long orderId,
        OrderStatus orderStatus,
        Double subTotal,
        Double deliveryFee,
        Double discount,
        Double totalAmount,
        LocalDateTime orderedAt
){
}
