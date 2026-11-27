package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.UserRequest;
import com.sunrise.foodflowapi.dto.UserResponse;
import com.sunrise.foodflowapi.dto.auth.AuthResponse;
import com.sunrise.foodflowapi.dto.auth.LoginRequest;
import com.sunrise.foodflowapi.entity.AppUser;
import com.sunrise.foodflowapi.enums.Role;
import com.sunrise.foodflowapi.exception.EmailAlreadyExistsException;
import com.sunrise.foodflowapi.exception.InvalidRefreshTokenException;
import com.sunrise.foodflowapi.mapping.UserMapper;
import com.sunrise.foodflowapi.repository.UserRepository;
import com.sunrise.foodflowapi.security.secuService.JwtService;
import com.sunrise.foodflowapi.security.secuService.RefreshTokenService;
import com.sunrise.foodflowapi.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class AuthServiceIMPL implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    private final RefreshTokenService refreshTokenService;

    @Override
    public UserResponse register(UserRequest request) {

        boolean emailExit = userRepository.existsByEmail(request.email());

        if (emailExit){
            throw new EmailAlreadyExistsException("Email already exits.");
        }

        AppUser user = userMapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.USER);
        user.setUserNames(request.userNames());

        AppUser savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser) ;
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        return tokensFor((UserDetails) authentication.getPrincipal());
    }

    @Override
    public void logout(String refreshToken) {

        refreshTokenService.revoke(refreshToken);

    }

    @Override
    public AuthResponse refresh(String refreshToken) {

        String email =refreshTokenService.use(refreshToken);

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidRefreshTokenException("user no longer exists"));

        return tokensFor(user);
    }


    private AuthResponse tokensFor(UserDetails user) {
        String token = jwtService.generateToken(user);
        String refreshToken = refreshTokenService.issue(user.getUsername());

        return new AuthResponse(
                token,
                refreshToken,
                "Bearer",
                jwtService.getExpiredIn(),
                user.getUsername());
    }
}
