package com.sunrise.foodflowapi.dto;

import com.sunrise.foodflowapi.enums.Role;

import java.time.LocalDateTime;
import java.util.Set;

public record UserResponse(
        Long userId,
        String name,
        String userNames,
        String email,
        Integer phone,
        Role role,
        LocalDateTime createdAt

) {
}
