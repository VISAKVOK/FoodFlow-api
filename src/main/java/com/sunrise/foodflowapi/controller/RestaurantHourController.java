package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.RestaurantHourRequest;
import com.sunrise.foodflowapi.dto.RestaurantHourResponse;
import com.sunrise.foodflowapi.service.RestaurantHourService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurantHours")
@RequiredArgsConstructor

public class RestaurantHourController {

    private final RestaurantHourService restaurantHourService;

    @GetMapping("/{restaurantId}/hours")
    public ResponseEntity<List<RestaurantHourResponse>> getRestaurantHour (@PathVariable Long restaurantId){

        return ResponseEntity.ok(restaurantHourService.getRestaurantHourByRestaurant(restaurantId));
    }

    @PutMapping("/{restaurantId}/hours")
    public ResponseEntity<List<RestaurantHourResponse>> updatedRestaurantHour (
            @PathVariable Long restaurantId,
            @RequestBody List<RestaurantHourRequest> request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(restaurantHourService.updatedRestaurantHour(restaurantId, request));
    }



}
