package com.sunrise.foodflowapi.dto;

import java.math.BigDecimal;

public record OrderItemAddOnResponse(

        Long orderItemAddOnId,
        String addOnName,
        BigDecimal price,
        Integer quantity
) {
}
