package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.MenuItemRequest;
import com.sunrise.foodflowapi.dto.MenuItemResponse;
import com.sunrise.foodflowapi.entity.MenuItems;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MenuItemMapper {

    @Mapping(source = "itemId", target = "itemsId")
    MenuItemResponse toResponse(MenuItems menuItems);
    MenuItems toEntity(MenuItemRequest request);

}
