package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.MenuCategoryRequest;
import com.sunrise.foodflowapi.dto.MenuCategoryResponse;
import com.sunrise.foodflowapi.service.MenuCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menuCategories")
@RequiredArgsConstructor

public class MenuCategoryController {

    private final MenuCategoryService menuCategoryService;

    @PostMapping("/{restaurantId}/categories")
    public ResponseEntity<MenuCategoryResponse> createdMenuCategory(@PathVariable Long restaurantId, @Valid @RequestBody MenuCategoryRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(menuCategoryService.createMenuCategory(restaurantId, request));
    }

    @GetMapping("/{menuCategory}/categories")
    public ResponseEntity<MenuCategoryResponse> getCategoryById(@PathVariable Long menuCategory) {

        return ResponseEntity.ok(menuCategoryService.getMenuCategoryById(menuCategory));
    }

    @PutMapping("/{menuCategoryId}")
    public ResponseEntity<MenuCategoryResponse> updatedMenuCategory(@PathVariable Long menuCategoryId, @RequestBody MenuCategoryRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(menuCategoryService.updatedCategory(menuCategoryId, request));
    }

}
