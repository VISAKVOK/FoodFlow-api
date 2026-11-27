package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.MenuCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuCategoryRepository extends JpaRepository<MenuCategory, Long> {


    List<MenuCategory> findByRestaurantRestaurantId(Long restaurantRestaurantId);

}
