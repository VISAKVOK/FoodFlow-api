package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.ReviewsRequest;
import com.sunrise.foodflowapi.dto.ReviewsResponse;
import com.sunrise.foodflowapi.entity.Order;
import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.entity.Reviews;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.ReviewsMapper;
import com.sunrise.foodflowapi.repository.OrderRepository;
import com.sunrise.foodflowapi.repository.RestaurantRepository;
import com.sunrise.foodflowapi.repository.ReviewRepository;
import com.sunrise.foodflowapi.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ReviewServiceIMPL implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ReviewsMapper reviewsMapper;
    private final OrderRepository orderRepository;
    private final RestaurantRepository restaurantRepository;

    @Override
    public ReviewsResponse createdReview(Long orderId, ReviewsRequest request) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", orderId));

        Reviews reviews = reviewsMapper.toEntity(request);

        reviews.setOrder(order);
        reviews.setUser(order.getUser());
        reviews.setRestaurant(order.getRestaurant());

        Reviews savedReview = reviewRepository.save(reviews);

        return reviewsMapper.toResponse(savedReview) ;
    }

    @Override
    public List<ReviewsResponse> getRestaurantReviewById(Long restaurantId) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("restaurant", restaurantId));

        List<Reviews> reviews =  reviewRepository.findByRestaurant(restaurant);

        return reviews.stream().map(reviewsMapper::toResponse).toList();
    }
}
