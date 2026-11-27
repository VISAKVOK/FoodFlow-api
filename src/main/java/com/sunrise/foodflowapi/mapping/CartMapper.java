package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.CartRequest;
import com.sunrise.foodflowapi.dto.CartResponse;
import com.sunrise.foodflowapi.entity.Cart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {

    CartResponse toResponse(Cart cart);
    Cart toEntity(CartRequest request);

}
