package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.MenuItemAddOns;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemAddOnsRepository extends JpaRepository<MenuItemAddOns, Long> {

    List<MenuItemAddOns> findByMenuItemsItemIdAndItemAddOnsIsAvailableTrue(Long menuItemId);

}
