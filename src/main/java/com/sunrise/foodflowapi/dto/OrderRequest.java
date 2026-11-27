package com.sunrise.foodflowapi.dto;

import com.sunrise.foodflowapi.entity.AppUser;
import com.sunrise.foodflowapi.enums.OrderStatus;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record OrderRequest(

        //@NotBlank(message = "Status is required!")
        OrderStatus orderStatus,
        @NotNull(message = "Sub total is required!")
        @Positive
        Double subTotal,
        Double deliveryFee,
        @Min(value = 15, message = "Discount must be at lest 15")
        @Max(value = 70, message = "Discount must be at least 70")
        @PositiveOrZero
        Double discount,
        @Positive
        @NotNull(message = "total amount is required!")
        Double totalAmount,
        LocalDateTime orderedAt,
        @NotNull(message = "RestaurantId is required!")
        Long restaurantId,
        AppUser appUser,
        @NotNull(message = "AddressId is required!")
        Long addressId,
        @NotNull(message = "PromotionId id is required!")
        Long promotionId

) {
}
