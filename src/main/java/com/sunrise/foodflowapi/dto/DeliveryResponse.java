package com.sunrise.foodflowapi.dto;

import com.sunrise.foodflowapi.enums.DeliveryStatus;

import java.time.LocalDateTime;

public record DeliveryResponse(

        Long deliveryId,
        DeliveryStatus deliveryStatus,
        LocalDateTime pickUpTime,
        LocalDateTime deliveredTime
) {
}
