package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.ReviewsRequest;
import com.sunrise.foodflowapi.dto.ReviewsResponse;
import com.sunrise.foodflowapi.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor

public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/{orderId}")
    public ResponseEntity<ReviewsResponse> createdReview(@PathVariable Long orderId, @RequestBody ReviewsRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reviewService.createdReview(orderId, request));
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<List<ReviewsResponse>> getRestaurantReviewById(@PathVariable Long restaurantId){

        return ResponseEntity.ok(reviewService.getRestaurantReviewById(restaurantId));
    }

}
