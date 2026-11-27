package com.sunrise.foodflowapi.dto;

import com.sunrise.foodflowapi.enums.DeliveryPartnerStatus;

public record DeliveryPartnerRequest(

        String vehicleTypes,
        String vehicleName,
        DeliveryPartnerStatus deliveryPartnerStatus,
        Double currentLatitude,
        Double currentLongitude,
        Long userId
) {
}
