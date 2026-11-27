package com.sunrise.foodflowapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDateTime;

public record RestaurantRequest(

        @NotBlank(message = "can't be Blank restaurant name")
        String restaurantName,
        @NotBlank(message = "can't be Blank with restaurant name")
        String description,
        @PositiveOrZero(message = "Phone number is positive.")
        Integer phone,
        @NotBlank(message = "can't be blank with address")
        String address,
        @NotNull(message = "can't be blank")
        Double latitude,
        @NotNull(message = "can't be blank")
        Double longitude,
        @NotBlank(message = "can't be blank")
        String status,
        @PastOrPresent(message = "Created can't be in the future!")
        LocalDateTime createdAt
) {
}
