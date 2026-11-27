package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.CartItemRequest;
import com.sunrise.foodflowapi.dto.CartItemResponse;
import com.sunrise.foodflowapi.entity.CartItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    CartItemResponse toResponse(CartItem cartItem);
    CartItem toEntity(CartItemRequest request);

}
