package com.sunrise.foodflowapi.dto;

import java.util.List;

public record MenuCategoryResponse(

        Long id,
        String categoryName,
        String description,
        List<MenuItemResponse> items
) {
}
