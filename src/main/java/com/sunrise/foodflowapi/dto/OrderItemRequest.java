package com.sunrise.foodflowapi.dto;

public record OrderItemRequest(
        String orderItemName,
        Integer quantities,
        Double unitPrice,
        Double subTotal,
        Long menuItemId
) {
}
