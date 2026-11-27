package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.entity.Order;
import com.sunrise.foodflowapi.entity.Restaurant;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "promotion_tbl")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long promotionId;
    @Column(unique = true, nullable = false)
    private String code;
    private String description;
    private String discountType;
    private Double discountValue;
    private Double minimumOrder;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean isActive;

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

}
