package com.sunrise.foodflowapi.dto;

public record AddressRequest(

        String addressName,
        String street,
        String city,
        Double latitude,
        Double longitude,
        Boolean isDefault

) {
}
