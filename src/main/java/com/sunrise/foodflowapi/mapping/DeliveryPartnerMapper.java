package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.DeliveryPartnerRequest;
import com.sunrise.foodflowapi.dto.DeliveryPartnerResponse;
import com.sunrise.foodflowapi.entity.DeliveryPartners;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DeliveryPartnerMapper {

    DeliveryPartnerResponse toResponse(DeliveryPartners deliveryPartners);
    DeliveryPartners toEntity(DeliveryPartnerRequest request);
    DeliveryPartners toEntity(@MappingTarget DeliveryPartners deliveryPartners, DeliveryPartnerRequest request);

}
