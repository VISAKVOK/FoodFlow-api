package com.sunrise.foodflowapi.dto;

import jakarta.validation.constraints.NotBlank;

public record MenuCategoryRequest(

        @NotBlank(message = "Can't be blank")
        String categoryName,
        @NotBlank(message = "Can't be blank")
        String description
) {
}
