package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.CartItemRequest;
import com.sunrise.foodflowapi.dto.CartItemResponse;
import com.sunrise.foodflowapi.entity.Cart;
import com.sunrise.foodflowapi.entity.CartItem;
import com.sunrise.foodflowapi.entity.MenuItems;
import com.sunrise.foodflowapi.entity.OrderItems;
import com.sunrise.foodflowapi.exception.NotFoundException;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.CartItemMapper;
import com.sunrise.foodflowapi.repository.CartItemRepository;
import com.sunrise.foodflowapi.repository.CartRepository;
import com.sunrise.foodflowapi.repository.MenuItemRepository;
import com.sunrise.foodflowapi.repository.OrderItemRepository;
import com.sunrise.foodflowapi.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class CartItemServiceIMPL implements CartItemService {

    private final CartItemRepository cartItemRepository;
    private final CartItemMapper cartItemMapper;
    private final CartRepository cartRepository;
    private final MenuItemRepository menuItemRepository;
    private final OrderItemRepository orderItemRepository;

    @Override
    public List<CartItemResponse> getMyCartItems(String username) {

        Cart cart = cartRepository.findByUserUserNames(username)
                .orElseThrow(() -> new NotFoundException("Cart not found!"));

        return cart.getCartItems().stream().map(cartItemMapper::toResponse).toList();
    }


    @Override
    public CartItemResponse createdCartItem(String username, CartItemRequest request) {

        Cart cart = cartRepository.findByUserUserNames(username)
                .orElseThrow(() -> new NotFoundException("Cart not found."));

        MenuItems menuItems = menuItemRepository.findById(request.menuItemId())
                .orElseThrow(() -> new ResourceNotFoundException("MenuItems ", request.menuItemId()));

        CartItem cartItem = cartItemMapper.toEntity(request);
        cartItem.setMenuItems(menuItems);

        cart.addCartItem(cartItem);

        cartItem = cartItemRepository.save(cartItem);

        return cartItemMapper.toResponse(cartItem);
    }

    @Override
    public CartItemResponse updatedCartItem(Long cardItemId, CartItemRequest request) {

        CartItem cartItem = cartItemRepository.findById(cardItemId).orElseThrow(()-> new ResourceNotFoundException("cart Item", cardItemId));

        cartItem.setQuantity(request.quantity());
        cartItem.setUnitPrice(request.unitPrice());

        cartItemRepository.save(cartItem);

        return cartItemMapper.toResponse(cartItem);
    }

    @Override
    public void removedCartItem(Long cartItemId) {

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(()-> new ResourceNotFoundException("cart item", cartItemId));

        cartItemRepository.delete(cartItem);
    }


}
