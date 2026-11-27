package com.sunrise.foodflowapi.security.secuService;

import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {

    String generateToken(UserDetails userDetails);
    String extractUsername(String token);
    long getExpiredIn();

}
