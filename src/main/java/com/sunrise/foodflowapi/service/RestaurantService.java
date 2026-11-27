package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.*;

import java.util.List;

public interface RestaurantService {

    PageResponse<RestaurantResponse> getAllRestaurant(int page, int size, String sort);
    RestaurantResponse getRestaurantById(Long restaurantId);
    List<MenuCategoryResponse> getRestaurantMenuById(Long restaurantId);
    RestaurantResponse createRestaurant(RestaurantRequest request);
    RestaurantResponse updatedRestaurant (Long restaurantId, RestaurantRequest request);

}

