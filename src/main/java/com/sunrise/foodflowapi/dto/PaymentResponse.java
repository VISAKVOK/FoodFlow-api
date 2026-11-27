package com.sunrise.foodflowapi.dto;

import java.time.LocalDateTime;

public record PaymentResponse(

        String paymentStatus,
        String transactionRefence,
        LocalDateTime paidAt

) {
}
