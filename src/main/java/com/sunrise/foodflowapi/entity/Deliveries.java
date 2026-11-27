package com.sunrise.foodflowapi.entity;

import com.sunrise.foodflowapi.enums.DeliveryStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "delivery_tbl")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class Deliveries {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deliveryId;
    @Enumerated(EnumType.STRING)
    private DeliveryStatus deliveryStatus;
    private LocalDateTime pickUpTime;
    private LocalDateTime deliveredTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_partners_id", nullable = false)
    private DeliveryPartners deliveryPartners;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

}
