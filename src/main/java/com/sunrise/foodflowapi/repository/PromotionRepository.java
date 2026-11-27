package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.Promotion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    Page<Promotion> findAllByActive(Boolean active, Pageable pageable);

    List<Promotion> findAllPromotionByRestaurantRestaurantId(Long restaurantRestaurantId);
}