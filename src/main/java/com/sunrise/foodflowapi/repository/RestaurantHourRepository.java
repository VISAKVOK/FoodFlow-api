package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.entity.RestaurantHours;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantHourRepository extends JpaRepository<RestaurantHours, Long> {

    List<RestaurantHours> findByRestaurant(Restaurant restaurant);

    void deleteByRestaurant(Restaurant restaurant);
    
}
