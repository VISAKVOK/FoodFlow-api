package com.sunrise.foodflowapi.dto;

import java.sql.Time;

public record RestaurantHourResponse(

        Long hourId,
        String dayOfWeek,
        Time openTime,
        Time closeTime,
        boolean isClose
) {
}
