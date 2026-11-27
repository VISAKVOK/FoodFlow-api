package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.CartRequest;
import com.sunrise.foodflowapi.dto.CartResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.entity.Cart;

import java.util.List;

public interface CartService {

    PageResponse<CartResponse> getAllCart(int page, int size, String sort);
    CartResponse createdCart(CartRequest request);
    void clearMyCart(String username);
    Cart getCurrentUserCart();
}
