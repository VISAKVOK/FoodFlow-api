package com.sunrise.foodflowapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Time;

@Entity
@Table(name = "restaurant_hour_tbl")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class RestaurantHours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hourId;
    private String dayOfWeek;
    private Time openTime;
    private Time closeTime;
    private boolean isClose;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

}
