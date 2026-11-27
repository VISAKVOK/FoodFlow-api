package com.sunrise.foodflowapi.dto;

public record ItemAddOnsResponse(


        Long addOnId,
        String addOnName,
        Double price,
        Boolean isAvailable
) {
}
