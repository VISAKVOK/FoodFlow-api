package com.sunrise.foodflowapi.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record CartItemRequest(

        @PositiveOrZero(message = "stock can't be negative")
        Integer quantity,
        @Positive(message = "Price must be grater than zero")
        Double unitPrice,
        @NotNull
        Long cartId,
        Long menuItemId
) {
}
