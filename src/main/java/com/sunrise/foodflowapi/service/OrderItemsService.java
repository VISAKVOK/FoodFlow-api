package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.OrderItemResponse;

import java.util.List;

public interface OrderItemsService {

    List<OrderItemResponse> getAllOrderItemByOrderId (Long orderId);
    OrderItemResponse getByOrderIdGetOrderItemId(Long orderId, Long orderItemId);


}
