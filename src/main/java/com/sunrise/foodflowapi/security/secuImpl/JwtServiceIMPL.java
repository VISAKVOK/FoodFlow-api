package com.sunrise.foodflowapi.security.secuImpl;

import com.sunrise.foodflowapi.security.secuService.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service

public class JwtServiceIMPL implements JwtService {

    private final SecretKey signingKey;
    private final long expirationMs;

    public JwtServiceIMPL(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.expiration-ms}") long expirationMs) {
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    @Override
    public String generateToken(UserDetails userDetails) {

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        Date now  = new Date();

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuer("FoodFlow-API")
                .claim("role", role)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expirationMs))
                .signWith(signingKey)
                .compact();
    }

    @Override
    public String extractUsername(String token) {
        return parse(token).getSubject();
    }

    @Override
    public long getExpiredIn() {
        return this.expirationMs;
    }

    private Claims parse(String token){

        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}
