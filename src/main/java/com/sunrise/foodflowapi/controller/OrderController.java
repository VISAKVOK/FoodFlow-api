package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.OrderRequest;
import com.sunrise.foodflowapi.dto.OrderResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.entity.Order;
import com.sunrise.foodflowapi.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {


    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createdOrder(@Valid @RequestBody OrderRequest request){

        OrderResponse order = orderService.createdOrder(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping
    public ResponseEntity<PageResponse<OrderResponse>> getAllOrderHistory(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "0") String sort
    ){

        return ResponseEntity.ok(orderService.getAllOrderHistory(page, size, sort));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrderHistoryById(@PathVariable Long orderId){

        return ResponseEntity.ok(orderService.getOrderHistoryById(orderId));
    }

    @PostMapping("/{orderId}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable Long orderId){

        OrderResponse response = orderService.cancelOrder(orderId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{restaurantId}/order")
    public ResponseEntity<List<OrderResponse>> getOrderByRestaurantId (@PathVariable Long restaurantId){

        return ResponseEntity.ok(orderService.getAllOrderByRestaurantId(restaurantId));
    }

    @PutMapping("/{orderId}/confirm")
    public ResponseEntity<OrderResponse> confirmOrder(
            @PathVariable Long orderId
    ) {
        return ResponseEntity.ok(
                orderService.confirmOrder(orderId)
        );
    }

}
