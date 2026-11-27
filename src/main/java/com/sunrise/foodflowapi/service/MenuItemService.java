package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.MenuItemRequest;
import com.sunrise.foodflowapi.dto.MenuItemResponse;
import com.sunrise.foodflowapi.entity.MenuItems;

import java.util.List;

public interface MenuItemService {

    MenuItemResponse createMenuItems(Long restaurantId, MenuItemRequest request);
    List<MenuItems> searchFoodItem (String itemName, Double price);
    MenuItemResponse getMenuItemById(Long itemId);
    void deleteMenuItem (Long itemId);

}
