package com.sunrise.foodflowapi.entity;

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
    private Boolean active;

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

}
