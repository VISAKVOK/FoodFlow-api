package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.MenuCategoryRequest;
import com.sunrise.foodflowapi.dto.MenuCategoryResponse;
import com.sunrise.foodflowapi.entity.MenuCategory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {MenuItemMapper.class})
public interface MenuCategoryMapper {

    @Mapping(target = "id", source = "categoryId")
    MenuCategoryResponse toResponse(MenuCategory menuCategory);
    MenuCategory toEntity(MenuCategoryRequest request);

    MenuCategory toEntity(@MappingTarget MenuCategory menuCategory, MenuCategoryRequest request);

}
