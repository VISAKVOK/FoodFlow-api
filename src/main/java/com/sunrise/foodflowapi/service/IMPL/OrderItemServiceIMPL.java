package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.OrderItemResponse;
import com.sunrise.foodflowapi.entity.Order;
import com.sunrise.foodflowapi.entity.OrderItems;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.OrderItemMapper;
import com.sunrise.foodflowapi.repository.OrderItemRepository;
import com.sunrise.foodflowapi.repository.OrderRepository;
import com.sunrise.foodflowapi.service.OrderItemsService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class OrderItemServiceIMPL implements OrderItemsService {

    private final OrderItemRepository orderItemRepository;
    private final OrderItemMapper orderItemMapper;
    private final OrderRepository orderRepository;

    @Transactional
    @Override
    public List<OrderItemResponse> getAllOrderItemByOrderId(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order ", orderId));

        return order.getOrderItems()
                .stream()
                .map(orderItemMapper::toResponse)
                .toList();
    }

    @Transactional
    @Override
    public OrderItemResponse getByOrderIdGetOrderItemId(Long orderId, Long orderItemId) {

        OrderItems orderItems =  orderItemRepository.findByOrderItemIdAndOrderOrderId(orderItemId, orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order ", orderItemId));

        return orderItemMapper.toResponse(orderItems);
    }
}
