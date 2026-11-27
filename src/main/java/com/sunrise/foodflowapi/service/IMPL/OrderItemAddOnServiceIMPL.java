package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.OrderItemAddOnResponse;
import com.sunrise.foodflowapi.entity.OrderItemAddOns;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.OrderItemAddOnMapper;
import com.sunrise.foodflowapi.repository.OrderItemAddOnRepository;
import com.sunrise.foodflowapi.service.OrderItemAddOnService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class OrderItemAddOnServiceIMPL implements OrderItemAddOnService {

    private final OrderItemAddOnRepository orderItemAddOnRepository;
    private final OrderItemAddOnMapper orderItemAddOnMapper;

    @Override
    @Transactional
    public List<OrderItemAddOnResponse> gteAllItemsAddOn(
            Long orderId,
            Long orderItemId) {

        return orderItemAddOnRepository
                .findByOrderItems_Order_OrderIdAndOrderItems_OrderItemId(
                        orderId, orderItemId
                )
                .stream()
                .map(orderItemAddOnMapper::toResponse)
                .toList();
    }

    @Override
    public OrderItemAddOnResponse getOrderItemAddOnById(Long orderId, Long orderItemId, Long orderItemAddOnId) {

        OrderItemAddOns addon = orderItemAddOnRepository
                .findByOrderItems_Order_OrderIdAndOrderItems_OrderItemIdAndOrderItemAddOnId(
                        orderId, orderItemId, orderItemAddOnId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order item add-on", orderItemAddOnId
                        ));

        return orderItemAddOnMapper.toResponse(addon);
    }
}
