package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.OrderItemRequest;
import com.sunrise.foodflowapi.dto.OrderItemResponse;
import com.sunrise.foodflowapi.entity.CartItem;
import com.sunrise.foodflowapi.entity.OrderItems;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    OrderItemResponse toResponse(OrderItems orderItems);
    OrderItems toEntity(OrderItemRequest request);
//    @Mapping(target = "quantities", source = "quantity")
//    OrderItems toEntity(OrderItems orderItems, CartItem cartItem);
}
