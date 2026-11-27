package com.sunrise.foodflowapi.dto;

import java.sql.Time;

public record RestaurantHourRequest(

        String dayOfWeek,
        Time openTime,
        Time closeTime,
        boolean isClose

) {
}
