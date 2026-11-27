package com.sunrise.foodflowapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "add_ons_tbl")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class ItemAddOns {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addOnId;
    private String addOnName;
    private Double price;
    private Boolean isAvailable;

    @OneToMany(mappedBy = "itemAddOns", cascade = CascadeType.ALL, orphanRemoval = true)
    List<MenuItemAddOns> menuItemAddOns = new ArrayList<>();


}
