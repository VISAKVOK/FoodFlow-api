package com.sunrise.foodflowapi.dto;

import java.time.LocalDateTime;

public record CartResponse(

        Long cartId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
