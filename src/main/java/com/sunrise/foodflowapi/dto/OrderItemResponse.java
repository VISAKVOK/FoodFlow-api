package com.sunrise.foodflowapi.dto;

public record OrderItemResponse(

        Long orderItemId,
        String orderItemName,
        Integer quantity,
        Double unitPrice,
        Double subTotal
) {
}
