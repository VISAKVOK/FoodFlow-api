package com.sunrise.foodflowapi.dto;

import java.time.LocalDateTime;

public record PromotionResponse(

        String code,
        Long promotionId,
        String description,
        String discountType,
        Double discountValue,
        Double minimumOrder,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Boolean active
) {
}
