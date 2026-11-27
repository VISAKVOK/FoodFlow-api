package com.sunrise.foodflowapi.entity;

import com.sunrise.foodflowapi.enums.PaymentMethod;
import com.sunrise.foodflowapi.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment_tbl")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;
    @Enumerated(EnumType.STRING)
    PaymentMethod paymentMethod;
    @Enumerated(EnumType.STRING)
    PaymentStatus paymentStatus;
    private double amount;
    private String transactionRefence;
    private LocalDateTime paidAt;

    @PrePersist
    protected void paidAt(){
        paidAt = LocalDateTime.now();
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

}
