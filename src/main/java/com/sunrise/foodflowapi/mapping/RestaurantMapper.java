package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.RestaurantRequest;
import com.sunrise.foodflowapi.dto.RestaurantResponse;
import com.sunrise.foodflowapi.entity.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

//@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
@Mapper(componentModel = "spring",
        uses = {MenuCategoryMapper.class})
public interface RestaurantMapper {

    @Mapping(target = "id", source = "restaurantId")
    RestaurantResponse toResponse(Restaurant restaurant);
    Restaurant toEntity(RestaurantRequest request);

}
