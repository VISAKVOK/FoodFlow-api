package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.RestaurantHourRequest;
import com.sunrise.foodflowapi.dto.RestaurantHourResponse;
import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.entity.RestaurantHours;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RestaurantHourMapper {

    RestaurantHourResponse toResponse(RestaurantHours restaurantHours);
    RestaurantHours toEntity(RestaurantHourRequest request);

    RestaurantHours toEntity(RestaurantHourRequest request, Restaurant restaurant);
}
