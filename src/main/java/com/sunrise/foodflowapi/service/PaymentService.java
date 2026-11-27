package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.PaymentRequest;
import com.sunrise.foodflowapi.dto.PaymentResponse;
import com.sunrise.foodflowapi.entity.Payment;

import java.util.List;

public interface PaymentService {

    PaymentResponse createdPayment(Long orderId, PaymentRequest request);
    List<PaymentResponse> getOrderPaymentById (Long orderId);

}
