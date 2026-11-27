package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.PaymentRequest;
import com.sunrise.foodflowapi.dto.PaymentResponse;
import com.sunrise.foodflowapi.entity.Payment;
import com.sunrise.foodflowapi.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor

public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/{orderId}")
    public ResponseEntity<PaymentResponse> createdPayment(
            @PathVariable Long orderId,
            @RequestBody PaymentRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.createdPayment(orderId, request));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<List<PaymentResponse>> getOrderPaymentById(@PathVariable Long orderId){

        return ResponseEntity.ok(paymentService.getOrderPaymentById(orderId));
    }




}
