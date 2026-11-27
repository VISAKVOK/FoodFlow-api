package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

}
