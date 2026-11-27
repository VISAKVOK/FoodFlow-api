package com.sunrise.foodflowapi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "order_item_add_on_tbl")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class OrderItemAddOns {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemAddOnId;
    private String addOnName;
    private BigDecimal price;
    private Integer quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_items", nullable = false)
    @JsonIgnore
    private OrderItems orderItems;

}
