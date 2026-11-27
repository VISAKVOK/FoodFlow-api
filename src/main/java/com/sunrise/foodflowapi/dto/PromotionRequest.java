package com.sunrise.foodflowapi.dto;

import java.time.LocalDateTime;

public record PromotionRequest(

        String code,
        String description,
        String discountType,
        Double discountValue,
        Double minimumOrder,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Boolean active
) {
}
