package com.sunrise.foodflowapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "menu_item_add_ons_tbl")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class MenuItemAddOns {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long menuItemAddOnsId;

    @ManyToOne
    @JoinColumn(name = "item_add_on_id", nullable = false)
    private ItemAddOns itemAddOns;

    @ManyToOne
    @JoinColumn(name = "menu_items_id", nullable = false)
    private MenuItems menuItems;

}
