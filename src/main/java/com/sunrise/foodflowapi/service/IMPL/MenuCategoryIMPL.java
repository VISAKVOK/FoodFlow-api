package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.MenuCategoryRequest;
import com.sunrise.foodflowapi.dto.MenuCategoryResponse;
import com.sunrise.foodflowapi.entity.MenuCategory;
import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.MenuCategoryMapper;
import com.sunrise.foodflowapi.repository.MenuCategoryRepository;
import com.sunrise.foodflowapi.repository.RestaurantRepository;
import com.sunrise.foodflowapi.service.MenuCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class MenuCategoryIMPL implements MenuCategoryService {

    private final MenuCategoryRepository menuCategoryRepository;
    private final MenuCategoryMapper menuCategoryMapper;
    private final RestaurantRepository restaurantRepository;

    @Override
    public MenuCategoryResponse createMenuCategory(Long restaurantId ,MenuCategoryRequest request){

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(()-> new ResourceNotFoundException("Restaurant", restaurantId));

        MenuCategory menuCategory = menuCategoryMapper.toEntity(request);

        menuCategory.setRestaurant(restaurant);

        MenuCategory savedMenuCategory = menuCategoryRepository.save(menuCategory);

        return menuCategoryMapper.toResponse(savedMenuCategory);
    }

    // get menu category got ( pass restaurant id get list of menu category )
    @Override
    public MenuCategoryResponse getMenuCategoryById(Long menuCategoryId) {

        MenuCategory menuCategory1 = menuCategoryRepository.findById(menuCategoryId)
                .orElseThrow(() -> new ResourceNotFoundException("menu category", menuCategoryId));

        return menuCategoryMapper.toResponse(menuCategory1);
    }

    @Override
    public MenuCategoryResponse updatedCategory(Long menuCategoryId, MenuCategoryRequest request) {

        MenuCategory menuCategory = menuCategoryRepository.findById(menuCategoryId)
                .orElseThrow(()-> new ResourceNotFoundException("MenuCategory", menuCategoryId));

        menuCategoryMapper.toEntity(menuCategory, request);

        MenuCategory savedMenuCategory = menuCategoryRepository.save(menuCategory);

        return menuCategoryMapper.toResponse(savedMenuCategory);
    }
}
