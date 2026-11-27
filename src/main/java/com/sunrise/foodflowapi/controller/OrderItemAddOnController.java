package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.OrderItemAddOnResponse;
import com.sunrise.foodflowapi.service.OrderItemAddOnService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ordersItemAddon")
@RequiredArgsConstructor
public class OrderItemAddOnController {

    private final OrderItemAddOnService orderItemAddOnService;

    @GetMapping("/orders/{orderId}/items/{orderItemId}/addons")
    public ResponseEntity<List<OrderItemAddOnResponse>> gteAllItemsAddOn(
            @PathVariable Long orderId,
            @PathVariable Long orderItemId) {

        return ResponseEntity.ok(orderItemAddOnService.gteAllItemsAddOn(orderId, orderItemId));
    }

    @GetMapping("/orders/{orderId}/items/{orderItemId}/orderItemAddOn/{orderItemAddOnId}")
    public ResponseEntity<OrderItemAddOnResponse> getOrderItemAddOnById(
            @PathVariable Long orderId,
            @PathVariable Long orderItemId,
            @PathVariable Long orderItemAddOnId){

        return ResponseEntity.ok(orderItemAddOnService.getOrderItemAddOnById(orderId, orderItemId, orderItemAddOnId));
    }
}
