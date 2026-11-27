package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.OrderItemAddOnRequest;
import com.sunrise.foodflowapi.dto.OrderItemAddOnResponse;
import com.sunrise.foodflowapi.entity.OrderItemAddOns;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderItemAddOnMapper {

    OrderItemAddOnResponse toResponse(OrderItemAddOns orderItemAddOns);
    OrderItemAddOns toEntity(OrderItemAddOnRequest request);

}
