package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.RestaurantHourRequest;
import com.sunrise.foodflowapi.dto.RestaurantHourResponse;

import java.util.List;

public interface RestaurantHourService {

    List<RestaurantHourResponse> getRestaurantHourByRestaurant (Long restaurantId);
    List<RestaurantHourResponse> updatedRestaurantHour (Long restaurantId, List<RestaurantHourRequest> request);


}
