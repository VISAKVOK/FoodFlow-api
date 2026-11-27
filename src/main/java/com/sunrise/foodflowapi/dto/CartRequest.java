package com.sunrise.foodflowapi.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDateTime;

public record CartRequest(

        @PastOrPresent(message = "created that can't be in future.")
        LocalDateTime createdAt,
        @FutureOrPresent(message = "Update time must be now or in the future")
        LocalDateTime updatedAt,
        @NotNull(message = "ID is required!")
        Long restaurantId,
        @NotNull(message = "User Id is required!")
        Long userId
) {
}
