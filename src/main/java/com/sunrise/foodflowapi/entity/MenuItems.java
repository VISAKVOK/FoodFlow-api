package com.sunrise.foodflowapi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "menu_item_tbl")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class MenuItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;
    private String itemName;
    private String description;
    private Double price;
    private String imagesURL;
    private Boolean isAvailable;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_category_id", nullable = false)
    @JsonIgnore
    private MenuCategory menuCategory;

    @OneToMany(mappedBy = "menuItems", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuItemAddOns> menuItemAddOns = new ArrayList<>();

    @OneToMany(mappedBy = "menuItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItems> orderItems;

    @OneToMany(mappedBy = "menuItems", cascade = CascadeType.ALL, orphanRemoval = true)
    List<CartItem> cartItems = new ArrayList<>();

}
