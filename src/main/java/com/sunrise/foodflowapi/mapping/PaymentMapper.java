package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.PaymentRequest;
import com.sunrise.foodflowapi.dto.PaymentResponse;
import com.sunrise.foodflowapi.entity.Payment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    PaymentResponse toResponse(Payment payment);
    Payment toEntity(PaymentRequest request);

}
