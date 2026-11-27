package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.MenuItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MenuItemRepository extends JpaRepository<MenuItems, Long>, JpaSpecificationExecutor<MenuItems> {


}
