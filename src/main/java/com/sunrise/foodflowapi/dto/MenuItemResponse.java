package com.sunrise.foodflowapi.dto;

public record MenuItemResponse(

        Long itemsId,
        String itemName,
        String description,
        Double price,
        String imagesURL,
        Boolean isAvailable,
        Long menuItemId
){
}
