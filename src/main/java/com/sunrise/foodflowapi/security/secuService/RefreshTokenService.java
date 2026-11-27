package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.entity.AppUser;

public interface RefreshTokenService {

    String createdRefreshToken (AppUser user);
    void revokeRefreshToken(String rawRefreshToken);
    long getExpirationSeconds();

}
