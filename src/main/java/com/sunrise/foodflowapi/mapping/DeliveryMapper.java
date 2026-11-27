package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.DeliveryRequest;
import com.sunrise.foodflowapi.dto.DeliveryResponse;
import com.sunrise.foodflowapi.entity.Deliveries;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DeliveryMapper {

    DeliveryResponse toResponse(Deliveries deliveries);
    Deliveries toEntity(DeliveryRequest request);

}
