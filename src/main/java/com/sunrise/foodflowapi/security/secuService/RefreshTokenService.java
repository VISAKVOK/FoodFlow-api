package com.sunrise.foodflowapi.security.secuService;

public interface RefreshTokenService {

    String issue(String email);
    String use(String token);
    void revoke(String token);

}
