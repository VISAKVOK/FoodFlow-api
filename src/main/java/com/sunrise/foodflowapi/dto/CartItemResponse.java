package com.sunrise.foodflowapi.dto;

public record CartItemResponse(

        Long cartItemId,
        Integer quantity,
        Double unitPrice
) {
}
