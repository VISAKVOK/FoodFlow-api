package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.DeliveryResponse;
import com.sunrise.foodflowapi.entity.Deliveries;
import com.sunrise.foodflowapi.entity.Order;
import com.sunrise.foodflowapi.enums.DeliveryStatus;
import com.sunrise.foodflowapi.enums.OrderStatus;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.DeliveryMapper;
import com.sunrise.foodflowapi.repository.DeliveryRepository;
import com.sunrise.foodflowapi.repository.OrderRepository;
import com.sunrise.foodflowapi.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class DeliveryServiceIMPL implements DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final DeliveryMapper deliveryMapper;
    private final OrderRepository orderRepository;

    @Override
    public DeliveryResponse createdDelivery(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order Id ", orderId));

        if (order.getOrderStatus() != OrderStatus.CONFIRMED){
            throw new  IllegalStateException("Only order confirm can be Delivery!");
        }

        if (deliveryRepository.existsByOrder_OrderId(orderId)){
            throw new IllegalStateException("A delivery already exists for this order.");
        }

        Deliveries deliveries = new Deliveries();
        deliveries.setDeliveryStatus(DeliveryStatus.WAITING_FOR_RIDER);

        Deliveries savedDeliver = deliveryRepository.save(deliveries);

        return deliveryMapper.toResponse(savedDeliver);
    }
}
