package com.sunrise.foodflowapi.dto;

import com.sunrise.foodflowapi.entity.MenuCategory;

import java.time.LocalDateTime;
import java.util.List;

public record RestaurantResponse(

        Long id,
        String restaurantName,
        String description,
        Integer phone,
        String address,
        Double latitude,
        Double longitude,
        String status,
        LocalDateTime createdAt,
        List<MenuCategoryResponse> categories

) {
}
