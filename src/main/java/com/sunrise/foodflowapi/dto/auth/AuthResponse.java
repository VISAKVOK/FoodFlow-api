package com.sunrise.foodflowapi.dto.auth;

public record AuthResponse(

        String token,
        String refreshToken,
        String bearer,
        Long expiresIn,
        String email

) {
}
