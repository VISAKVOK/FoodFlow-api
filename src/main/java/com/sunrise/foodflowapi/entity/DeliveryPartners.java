package com.sunrise.foodflowapi.entity;

import com.sunrise.foodflowapi.enums.DeliveryPartnerStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "delivery_partners_tbl")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class DeliveryPartners {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deliveryPartnerId;
    private String vehicleTypes;
    private String vehicleName;
    @Enumerated(EnumType.STRING)
    DeliveryPartnerStatus deliveryPartnerStatus;
    private Double currentLatitude;
    private Double currentLongitude;

    @OneToMany(mappedBy = "deliveryPartners", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Deliveries> deliveries = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

}
