package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.MenuItemRequest;
import com.sunrise.foodflowapi.dto.MenuItemResponse;
import com.sunrise.foodflowapi.entity.MenuItems;
import com.sunrise.foodflowapi.service.MenuItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/menuItems")
@RequiredArgsConstructor

public class MenuItemController {

    private final MenuItemService menuItemService;

    @PostMapping("/{restaurantId}")
    public ResponseEntity<MenuItemResponse> createMenuItems(@PathVariable Long restaurantId, @Valid @RequestBody MenuItemRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(menuItemService.createMenuItems(restaurantId, request));
    }

    @GetMapping
    public ResponseEntity<List<MenuItems>> searchFoodItems(
            @RequestParam(required = false) String itemName,
            @RequestParam(required = false) Double price ) {

        return ResponseEntity.ok(menuItemService.searchFoodItem(itemName, price));
    }

    @GetMapping("/{menuItems}")
    public ResponseEntity<MenuItemResponse> getMenuItemById(@PathVariable Long menuItems){

        return ResponseEntity.ok(menuItemService.getMenuItemById(menuItems));
    }

    @DeleteMapping("/{menuItemId}")
    public ResponseEntity<Void> deleteMenuItemById(@PathVariable Long menuItemId){

        menuItemService.deleteMenuItem(menuItemId);
        return ResponseEntity.noContent().build();
    }
}
