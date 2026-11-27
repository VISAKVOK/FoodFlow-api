package com.sunrise.foodflowapi.dto;


import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record UserRequest(

        @NotBlank(message = "Not blank with username")
        String userNames,
        @NotBlank(message = "Not blank with name")
        String name,
        @Email(message = "follow email structure")
        String email,
        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 20, message = "Password must be 8-20 characters")
        @Pattern(
                regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&]).+$",
                message = "Password must contain uppercase, lowercase, number, and special character"
        )
        String password,
        @NotBlank(message = "Phone number is required!")
        @Size(min = 9, max = 10, message = "Phone must be 9 to 10 number!")
        Integer phone,
        @NotBlank(message = "status is required")
        String status,
        @PastOrPresent(message = "Created should be in future")
        LocalDateTime createdAt
) {
}
