package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.OrderRequest;
import com.sunrise.foodflowapi.dto.OrderResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.entity.Order;

import java.util.List;

public interface OrderService {

    OrderResponse createdOrder(OrderRequest request);
    PageResponse<OrderResponse> getAllOrderHistory(int page, int size, String sort);
    OrderResponse getOrderHistoryById(Long orderId);
    OrderResponse cancelOrder(Long orderId);
    List<OrderResponse> getAllOrderByRestaurantId (Long restaurantId);
    OrderResponse confirmOrder(Long orderId);

}
