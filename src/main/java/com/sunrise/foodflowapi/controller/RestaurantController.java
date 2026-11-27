package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.MenuCategoryResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.dto.RestaurantRequest;
import com.sunrise.foodflowapi.dto.RestaurantResponse;
import com.sunrise.foodflowapi.service.RestaurantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
@RequiredArgsConstructor

public class RestaurantController {

    private final RestaurantService restaurantService;

    @GetMapping
    public ResponseEntity<PageResponse<RestaurantResponse>> getAllRestaurant(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "0") String sort
    ){

        return ResponseEntity.ok(restaurantService.getAllRestaurant(page, size, sort));
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<RestaurantResponse> getRestaurantById(@PathVariable Long restaurantId){

        return ResponseEntity.ok(restaurantService.getRestaurantById(restaurantId));
    }

    @GetMapping("/{restaurantId}/menu-categoires")
    public ResponseEntity<List<MenuCategoryResponse>> getRestaurantMenuById (@PathVariable Long restaurantId){

        return ResponseEntity.ok(restaurantService.getRestaurantMenuById(restaurantId));
    }

    @PostMapping
    public ResponseEntity<RestaurantResponse> createRestaurant(@Valid @RequestBody RestaurantRequest request){

        return ResponseEntity.status(HttpStatus.CREATED).body(restaurantService.createRestaurant(request));
    }

    @PostMapping("/{restaurantId}")
    public ResponseEntity<RestaurantResponse> updatedRestaurant(@Valid @RequestBody RestaurantRequest request, @PathVariable Long restaurantId){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(restaurantService.updatedRestaurant(restaurantId, request));
    }

}
