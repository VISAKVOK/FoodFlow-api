package com.sunrise.foodflowapi.dto;

import java.time.LocalDateTime;

public record ReviewsRequest(

        Integer rating,
        String comment,
        Long userId,
        Long restaurantId,
        Long orderId
) {
}
