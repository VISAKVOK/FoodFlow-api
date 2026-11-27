package com.sunrise.foodflowapi.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor

public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) throws Exception {

        http
                // Disable default security mechanisms
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)

                // JWT authentication is stateless
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Authorization rules
                .authorizeHttpRequests(req -> req

                        // 1. Public authentication endpoints
                        .requestMatchers("/auths/**").permitAll()

                        // 2. Public GET endpoints
                        .requestMatchers(
                                HttpMethod.GET,
                                "/promotions/**",
                                "/menuItems/**",
                                "/addons/**",
                                "/menuCategories/**",
                                "/restaurants/**"
                        ).permitAll()

                        // 3. Customer authenticated endpoints
                        .requestMatchers(
                                "/users/me/**",
                                "/carts/**",
                                "/cartItems/**",
                                "/address/**",
                                "/orders/**",
                                "/order-item/**",
                                "/ordersItemAddon/**",
                                "/payments/**"
                        ).authenticated()

                        // 4. Restaurant owner permissions
                        .requestMatchers(
                                HttpMethod.GET,
                                "/restaurantHours/**"
                        ).hasAnyRole("RESTAURANT_OWNER", "ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/v1/images/upload",
                                "/menuCategories/**",
                                "/menuItems/**",
                                "/promotions/**",
                                "/restaurants/**",
                                "/restaurantHours/**"
                        ).hasAnyRole("RESTAURANT_OWNER", "ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/menuCategories/**",
                                "/menuItems/**",
                                "/promotions/**",
                                "/restaurants/**",
                                "/restaurantHours/**"
                        ).hasAnyRole("RESTAURANT_OWNER", "ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/menuCategories/**",
                                "/menuItems/**",
                                "/promotions/**",
                                "/restaurantHours/**"
                        ).hasAnyRole("RESTAURANT_OWNER", "ADMIN")

                        // 5. Review permissions
                        .requestMatchers(
                                HttpMethod.GET,
                                "/reviews/**"
                        ).hasAnyRole("RESTAURANT_OWNER", "ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/reviews/**"
                        ).hasRole("CUSTOMER")

                        // 6. Admin-only endpoints
                        .requestMatchers("/delivery-partner/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/restaurants/**"
                        ).hasRole("ADMIN")

                        // 7. All other endpoints require authentication
                        .anyRequest().authenticated()
                )

                // Handle unauthorized requests
                .exceptionHandling(ex ->
                        ex.authenticationEntryPoint(
                                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
                        )
                )

                // Add JWT filter
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager
            (AuthenticationConfiguration configuration) throws Exception{
        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder(12);
    }



}
