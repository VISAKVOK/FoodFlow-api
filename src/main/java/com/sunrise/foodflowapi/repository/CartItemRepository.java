package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

}
