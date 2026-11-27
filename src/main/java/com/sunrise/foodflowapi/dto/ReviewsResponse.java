package com.sunrise.foodflowapi.dto;

import java.time.LocalDateTime;

public record ReviewsResponse(

        Long reviewId,
        Integer rating,
        String comment,
        LocalDateTime createdAt
) {
}
