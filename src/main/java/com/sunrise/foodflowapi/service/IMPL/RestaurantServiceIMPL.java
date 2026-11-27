package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.*;
import com.sunrise.foodflowapi.entity.MenuCategory;
import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.MenuCategoryMapper;
import com.sunrise.foodflowapi.mapping.RestaurantMapper;
import com.sunrise.foodflowapi.repository.MenuCategoryRepository;
import com.sunrise.foodflowapi.repository.RestaurantRepository;
import com.sunrise.foodflowapi.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class RestaurantServiceIMPL implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper restaurantMapper;
    private final MenuCategoryRepository menuCategoryRepository;
    private final MenuCategoryMapper menuCategoryMapper;
    public static final Set<String> SORTABLE = Set.of("restaurantName");
    public static final int MAX_SIZE = 50;

    @Override
    public PageResponse<RestaurantResponse> getAllRestaurant(int page, int size, String sort) {

        String sortField = SORTABLE.contains(sort) ? sort : "restaurantId";
        int maxSize = Math.min(size, MAX_SIZE);

        Pageable pageable = PageRequest.of(page, maxSize, Sort.by(sortField));
        Page<Restaurant> restaurantResponses  = restaurantRepository.findAll(pageable);

        List<RestaurantResponse> content = restaurantResponses
                .getContent()
                .stream()
                .map(restaurantMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                restaurantResponses.getSize(),
                restaurantResponses.getNumber(),
                restaurantResponses.getTotalElements(),
                restaurantResponses.getTotalPages()
        );
    }

    @Override
    public RestaurantResponse getRestaurantById(Long restaurantId) {
        return restaurantRepository
                .findById(restaurantId)
                .map(restaurantMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("restaurant", restaurantId));
    }

    @Override
    public List<MenuCategoryResponse> getRestaurantMenuById(Long restaurantId) {

        List<MenuCategory> categories = menuCategoryRepository.findByRestaurantRestaurantId(restaurantId);

        if (categories.isEmpty()){

            throw new ResourceNotFoundException("Category", restaurantId);
        }

        return categories.stream()
                .map(menuCategoryMapper::toResponse)
                .toList();
    }

    @Override
    public RestaurantResponse createRestaurant(RestaurantRequest request) {

        Restaurant restaurant = restaurantRepository.save(restaurantMapper.toEntity(request));

        return restaurantMapper.toResponse(restaurant);
    }

    @Override
    public RestaurantResponse updatedRestaurant(Long restaurantId, RestaurantRequest request) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", restaurantId));

        restaurant.setRestaurantName(request.restaurantName());
        restaurant.setDescription(request.description());
        restaurant.setPhone(request.phone());
        restaurant.setAddress(request.address());
        restaurant.setLatitude(request.latitude());
        restaurant.setLongitude(request.longitude());
        restaurant.setStatus(request.status());

        Restaurant savedRestaurant =  restaurantRepository.save(restaurant);

        return restaurantMapper.toResponse(savedRestaurant);

    }

}
