package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.ItemAddOnsRequest;
import com.sunrise.foodflowapi.dto.ItemAddOnsResponse;
import com.sunrise.foodflowapi.entity.ItemAddOns;
import com.sunrise.foodflowapi.entity.MenuItemAddOns;
import com.sunrise.foodflowapi.entity.MenuItems;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ItemAddOnsMapper {

    @Mapping(target = "addOnId", source = "itemAddOns.addOnId")
    @Mapping(target = "addOnName", source = "itemAddOns.addOnName")
    @Mapping(target = "price", source = "itemAddOns.price")
    @Mapping(target = "isAvailable", source = "itemAddOns.isAvailable")
    ItemAddOnsResponse toResponse(MenuItemAddOns menuItemAddOns);
    ItemAddOnsResponse toResponse(ItemAddOns itemAddOns);
    ItemAddOns toEntity(ItemAddOnsRequest request);
    ItemAddOns toEntity(ItemAddOnsRequest request,@MappingTarget ItemAddOns itemAddOns);

//    @Mapping(target = "menuItemAddOnsId", ignore = true)
//    @Mapping(target = "menuItems", source = "menuItems")
//    @Mapping(target = "itemAddOns", source = "itemAddOns")
//    MenuItemAddOns toEntity(MenuItems menuItems, ItemAddOns itemAddOns);

}
