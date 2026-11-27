package com.sunrise.foodflowapi.dto;

public record AddressResponse(

        Long addressIds,
        String addressName,
        String street,
        String city,
        Double latitude,
        Double longitude,
        Boolean isDefault
) {
}
