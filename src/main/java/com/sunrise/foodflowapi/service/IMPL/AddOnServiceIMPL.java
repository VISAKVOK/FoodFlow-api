package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.ItemAddOnsRequest;
import com.sunrise.foodflowapi.dto.ItemAddOnsResponse;
import com.sunrise.foodflowapi.entity.ItemAddOns;
import com.sunrise.foodflowapi.entity.MenuItemAddOns;
import com.sunrise.foodflowapi.entity.MenuItems;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.ItemAddOnsMapper;
import com.sunrise.foodflowapi.repository.ItemAddOnsRepository;
import com.sunrise.foodflowapi.repository.MenuItemAddOnsRepository;
import com.sunrise.foodflowapi.repository.MenuItemRepository;
import com.sunrise.foodflowapi.service.AddOnsService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class AddOnServiceIMPL implements AddOnsService {

    private final MenuItemAddOnsRepository menuItemAddOnsRepository;
    private final ItemAddOnsMapper itemAddOnsMapper;
    private final ItemAddOnsRepository itemAddOnsRepository;
    private final MenuItemRepository menuItemRepository;

    @Override
    public List<ItemAddOnsResponse> getAddOnsByItemId(Long itemId) {

        if (!menuItemRepository.existsById(itemId)){
            throw new ResourceNotFoundException("Item", itemId);
        }

        return menuItemAddOnsRepository
                .findByMenuItemsItemIdAndItemAddOnsIsAvailableTrue(itemId)
                .stream()
                .map(itemAddOnsMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ItemAddOnsResponse createdAddOnsSpecificItem(Long menuItemId, ItemAddOnsRequest request) {

        MenuItems menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new ResourceNotFoundException("MenuItem", menuItemId));

        ItemAddOns itemAddOns = itemAddOnsMapper.toEntity(request);
        ItemAddOns savedItemAddOns = itemAddOnsRepository.save(itemAddOns);

        MenuItemAddOns menuItemAddOns = new MenuItemAddOns();

        menuItemAddOns.setMenuItems(menuItem);
        menuItemAddOns.setItemAddOns(savedItemAddOns);

        menuItemAddOnsRepository.save(menuItemAddOns);

        return itemAddOnsMapper.toResponse(savedItemAddOns);
    }

    @Override
    public ItemAddOnsResponse updatedAddOnSpecificItem(Long menuItemId, Long addOnId, ItemAddOnsRequest request) {

        if (itemAddOnsRepository.existsById(menuItemId)){
            throw new ResourceNotFoundException("menuId", menuItemId);
        }

        ItemAddOns itemAddOns = itemAddOnsRepository.findById(addOnId)
                .orElseThrow(() -> new ResourceNotFoundException("addonId", addOnId));

        itemAddOnsMapper.toEntity(request, itemAddOns);

        ItemAddOns savedUpdated = itemAddOnsRepository.save(itemAddOns);

        return itemAddOnsMapper.toResponse(savedUpdated);
    }
}
