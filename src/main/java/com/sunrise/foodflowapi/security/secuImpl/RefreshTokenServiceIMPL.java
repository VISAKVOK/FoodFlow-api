package com.sunrise.foodflowapi.security.secuImpl;

import com.sunrise.foodflowapi.entity.RefreshToken;
import com.sunrise.foodflowapi.exception.InvalidRefreshTokenException;
import com.sunrise.foodflowapi.repository.RefreshTokenRepository;
import com.sunrise.foodflowapi.security.secuService.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceIMPL implements RefreshTokenService {
    private static final SecureRandom RANDOM = new SecureRandom();

    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${app.jwt.refresh-expiration-ms}")
    private long refreshExpirationMs;

    // 32 random bytes. Only its hash is stored; the token itself goes to the client once.
    @Override
    @Transactional
    public String issue(String email) {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);

        Instant expiresAt = Instant.now().plus(Duration.ofMillis(refreshExpirationMs));
        refreshTokenRepository.save(new RefreshToken(hash(token), email, expiresAt));
        return token;
    }

    // Uses the token up: it is revoked, and the caller gets the email back
    @Override
    @Transactional(noRollbackFor = InvalidRefreshTokenException.class)
    public String use(String token) {
        RefreshToken stored =
                refreshTokenRepository
                        .findByTokenHash(hash(token))
                        .orElseThrow(() -> new InvalidRefreshTokenException("unknown refresh token"));

        if (stored.isRevoked()) {
            // A used token came back: someone has a copy. End every session of this user.
            refreshTokenRepository.revokeAllFor(stored.getEmail());
            throw new InvalidRefreshTokenException("refresh token already used");
        }
        if (stored.getExpiresAt().isBefore(Instant.now())) {
            throw new InvalidRefreshTokenException("refresh token expired");
        }

        stored.setRevoked(true);
        return stored.getEmail();
    }

    @Override
    @Transactional
    public void revoke(String token) {
        refreshTokenRepository.findByTokenHash(hash(token)).ifPresent(t -> t.setRevoked(true));
    }

    private static String hash(String token) {
        try {
            byte[] digest =
                    MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
