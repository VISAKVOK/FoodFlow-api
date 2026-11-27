package com.sunrise.foodflowapi.dto;

import java.math.BigDecimal;

public record OrderItemAddOnRequest(

        String addOnName,
        BigDecimal price,
        Integer quantity
) {
}
