package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.dto.ReviewsResponse;
import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.entity.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Reviews, Long> {

    List<Reviews> findByRestaurant(Restaurant restaurant);
}
