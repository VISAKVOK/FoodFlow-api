package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.OrderRequest;
import com.sunrise.foodflowapi.dto.OrderResponse;
import com.sunrise.foodflowapi.entity.CartItem;
import com.sunrise.foodflowapi.entity.Order;
import com.sunrise.foodflowapi.entity.OrderItems;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponse toResponse(Order order);
    Order ToEntity(OrderRequest request);

}
