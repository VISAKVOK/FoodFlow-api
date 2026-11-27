package com.sunrise.foodflowapi.dto;

public record ItemAddOnsRequest(

        String addOnName,
        Double price,
        Boolean isAvailable
) {
}
