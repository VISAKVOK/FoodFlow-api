package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.MenuItemRequest;
import com.sunrise.foodflowapi.dto.MenuItemResponse;
import com.sunrise.foodflowapi.entity.MenuCategory;
import com.sunrise.foodflowapi.entity.MenuItems;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.MenuItemMapper;
import com.sunrise.foodflowapi.repository.MenuCategoryRepository;
import com.sunrise.foodflowapi.repository.MenuItemRepository;
import com.sunrise.foodflowapi.repository.RestaurantRepository;
import com.sunrise.foodflowapi.service.MenuItemService;
import com.sunrise.foodflowapi.specification.MenuItemSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemServiceIMPL implements MenuItemService {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemMapper menuItemMapper;
    private final MenuItemRepository menuItemRepository;
    private final MenuCategoryRepository menuCategoryRepository;

    @Override
    public MenuItemResponse createMenuItems(Long restaurantId, MenuItemRequest request) {

        restaurantRepository.findById(restaurantId)
                .orElseThrow(()-> new ResourceNotFoundException("Restaurant", restaurantId));

        MenuCategory menuCategory =
                menuCategoryRepository.findById(request.categoryId())
                        .orElseThrow(() -> new ResourceNotFoundException("MenuCategory", request.categoryId()));

        MenuItems menuItems = menuItemMapper.toEntity(request);

        menuItems.setMenuCategory(menuCategory);

        MenuItems savedMenuItem = menuItemRepository.save(menuItems);

        return menuItemMapper.toResponse(savedMenuItem);
    }

    @Override
    public List<MenuItems> searchFoodItem(String itemName, Double price) {

        Specification<MenuItems> spec = ((root, query, cb) -> cb.conjunction());

        if (itemName != null){

            spec = spec.and(MenuItemSpecification.hasName(itemName));
        }
        if (price != null){

            spec = spec.and(MenuItemSpecification.hasPrice(price));
        }

        return menuItemRepository.findAll(spec);
    }

    @Override
    public MenuItemResponse getMenuItemById(Long itemId) {

        MenuItems menuItems = menuItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Resource", itemId));

        return menuItemMapper.toResponse(menuItems);
    }

    @Override
    public void deleteMenuItem(Long itemId) {

        MenuItems menuItems = menuItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Resource", itemId));

        menuItemRepository.delete(menuItems);

    }

}
