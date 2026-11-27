package com.sunrise.foodflowapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MenuItemRequest(

        @NotBlank(message = "Can't be blank")
        String itemName,
        @NotBlank(message = "Can't be blank")
        String description,
        @Positive(message = "Price must be grater than zero")
        Double price,
        @NotBlank(message = "Can't be blank")
        String imagesURL,
        Boolean isAvailable,
        @NotNull(message = "ID can't be null")
        Long categoryId
) {
}
