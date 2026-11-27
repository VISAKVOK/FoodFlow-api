package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.OrderItemAddOnResponse;

import java.util.List;

public interface OrderItemAddOnService {

    List<OrderItemAddOnResponse> gteAllItemsAddOn(Long orderId, Long orderItemId);
    OrderItemAddOnResponse getOrderItemAddOnById(Long orderId, Long orderItemId, Long orderItemAddOnId);

}
