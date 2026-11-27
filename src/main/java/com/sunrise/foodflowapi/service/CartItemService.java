package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.CartItemRequest;
import com.sunrise.foodflowapi.dto.CartItemResponse;

import java.util.List;

public interface CartItemService {

    List<CartItemResponse> getMyCartItems(String username);
    CartItemResponse createdCartItem(String username, CartItemRequest request);
    CartItemResponse updatedCartItem(Long cardItemId, CartItemRequest request);
    void removedCartItem(Long cartItemId);

}
