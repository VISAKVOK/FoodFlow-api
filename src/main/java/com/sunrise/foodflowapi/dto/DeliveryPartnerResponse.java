package com.sunrise.foodflowapi.dto;

import com.sunrise.foodflowapi.enums.DeliveryPartnerStatus;

public record DeliveryPartnerResponse(

        Long deliveryPartnerId,
        String vehicleTypes,
        String vehicleName,
        DeliveryPartnerStatus deliveryPartnerStatus,
        Double currentLatitude,
        Double currentLongitude
) {
}
