package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.CartRequest;
import com.sunrise.foodflowapi.dto.CartResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.entity.AppUser;
import com.sunrise.foodflowapi.entity.Cart;
import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.exception.NotFoundException;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.CartMapper;
import com.sunrise.foodflowapi.repository.CartRepository;
import com.sunrise.foodflowapi.repository.RestaurantRepository;
import com.sunrise.foodflowapi.repository.UserRepository;
import com.sunrise.foodflowapi.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class CartServiceIMPL implements CartService {

    private final CartRepository cartRepository;
    private final CartMapper cartMapper;
    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;
    public static final Set<String> SORTABLE = Set.of("cartId");
    public static final int MAX_SIZE = 50;

    @Override
    public PageResponse<CartResponse> getAllCart(int page, int size, String sort) {

        String sortField = SORTABLE.contains(sort) ? sort : "cardId";

        int maxSize = Math.min(size, MAX_SIZE);
        Pageable pageable = PageRequest.of(page, maxSize, Sort.by(sortField));

        Page<Cart> cartPage =  cartRepository.findAll(pageable);

        List<CartResponse> content = cartPage
                .getContent()
                .stream()
                .map(cartMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                cartPage.getSize(),
                cartPage.getNumber(),
                cartPage.getTotalElements(),
                cartPage.getTotalPages()
        );
    }

    @Override
    public CartResponse createdCart(CartRequest request) {

        Restaurant restaurant = restaurantRepository.findById(request.restaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("restaurant", request.restaurantId()));


        AppUser user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User ", request.userId()));

        Cart cart = new Cart();
        cart.setRestaurant(restaurant);
        cart.setUser(user);
        Cart savedCart = cartRepository.save(cart);
        return cartMapper.toResponse(savedCart);

    }

    @Override
    public void clearMyCart(String username) {

        Cart cart = cartRepository.findByUserUserNames(username)
                .orElseThrow(() -> new NotFoundException("Cart not found."));

        cartRepository.delete(cart);

    }

    @Override
    public Cart getCurrentUserCart() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Email not found!"));

        return cartRepository.findByUserUserId(user.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("UserId", user.getUserId()));
    }

}
