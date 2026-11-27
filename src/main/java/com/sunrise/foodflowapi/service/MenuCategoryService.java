package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.MenuCategoryRequest;
import com.sunrise.foodflowapi.dto.MenuCategoryResponse;

public interface MenuCategoryService {

    MenuCategoryResponse createMenuCategory( Long restaurantId, MenuCategoryRequest request);
    MenuCategoryResponse getMenuCategoryById (Long menuCategory);
    MenuCategoryResponse updatedCategory(Long menuCategoryId, MenuCategoryRequest request);


}
