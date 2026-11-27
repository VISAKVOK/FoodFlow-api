package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.ReviewsRequest;
import com.sunrise.foodflowapi.dto.ReviewsResponse;

import java.util.List;

public interface ReviewService {

    ReviewsResponse createdReview (Long orderId, ReviewsRequest request);
    List<ReviewsResponse> getRestaurantReviewById(Long restaurantId);

}
