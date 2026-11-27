package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.OrderItemResponse;
import com.sunrise.foodflowapi.service.OrderItemsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/order-item")
@RequiredArgsConstructor

public class OrderItemController {

    private final OrderItemsService orderItemsService;

    @GetMapping("/{orderId}")
    public ResponseEntity<List<OrderItemResponse>> getAllOrderItemByOrderId(@PathVariable Long orderId){

        return ResponseEntity.ok(orderItemsService.getAllOrderItemByOrderId(orderId));
    }

    @GetMapping("/{orderId}/items/{orderItemId}")
    public ResponseEntity<OrderItemResponse> getByOrderIdGetOrderItemId(
            @PathVariable Long orderId,
            @PathVariable  Long orderItemId){

        return ResponseEntity.ok(orderItemsService.getByOrderIdGetOrderItemId(orderId, orderItemId));

    }

}
