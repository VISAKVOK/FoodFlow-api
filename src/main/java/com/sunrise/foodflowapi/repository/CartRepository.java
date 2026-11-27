package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByUserUserNames(String username);

    Optional<Cart> findByUserUserId(Long userUserId);
}