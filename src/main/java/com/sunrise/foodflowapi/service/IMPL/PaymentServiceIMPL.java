package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.PaymentRequest;
import com.sunrise.foodflowapi.dto.PaymentResponse;
import com.sunrise.foodflowapi.entity.Order;
import com.sunrise.foodflowapi.entity.Payment;
import com.sunrise.foodflowapi.enums.PaymentStatus;
import com.sunrise.foodflowapi.exception.DuplicationPaymentException;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.PaymentMapper;
import com.sunrise.foodflowapi.repository.OrderRepository;
import com.sunrise.foodflowapi.repository.PaymentRepository;
import com.sunrise.foodflowapi.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RequiredArgsConstructor
@Service

public class PaymentServiceIMPL implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final OrderRepository orderRepository;

    @Override
    public PaymentResponse createdPayment(Long orderId, PaymentRequest request) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new ResourceNotFoundException("Order", orderId));

        if (order.getTotalAmount() != (request.amount())){

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Payment amount must match order.");
        }

        if (paymentRepository.existsByOrderAndPaymentStatus(order, PaymentStatus.COMPLETED)){
            throw new DuplicationPaymentException("Order has already paid.");
        }

        Payment payment = paymentMapper.toEntity(request);
        payment.setPaymentStatus(PaymentStatus.COMPLETED);
        payment.setOrder(order);
        Payment savedPayment =  paymentRepository.save(payment);

        return paymentMapper.toResponse(savedPayment) ;
    }

    @Override
    public List<PaymentResponse> getOrderPaymentById(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", orderId));

        List<Payment> payments = paymentRepository.findByOrder(order);

        return payments
                .stream()
                .map(paymentMapper::toResponse)
                .toList();
    }
}
