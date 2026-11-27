package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.Order;
import com.sunrise.foodflowapi.entity.Payment;
import com.sunrise.foodflowapi.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    boolean existsByOrderAndPaymentStatus(Order order, PaymentStatus paymentStatus);
    List<Payment> findByOrder(Order order);
}
