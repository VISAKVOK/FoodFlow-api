package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.ItemAddOns;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemAddOnsRepository extends JpaRepository<ItemAddOns, Long> {

}
