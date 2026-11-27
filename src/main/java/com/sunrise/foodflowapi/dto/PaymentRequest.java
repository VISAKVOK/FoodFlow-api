package com.sunrise.foodflowapi.dto;

import com.sunrise.foodflowapi.enums.PaymentMethod;
import com.sunrise.foodflowapi.enums.PaymentStatus;

import java.time.LocalDateTime;

public record PaymentRequest(

        PaymentMethod paymentMethod,
        Double amount,
        String transactionRefence,
        LocalDateTime paidAt
) {
}
