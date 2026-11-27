package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.entity.Promotion;
import com.sunrise.foodflowapi.dto.PromotionRequest;
import com.sunrise.foodflowapi.dto.PromotionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PromotionMapper {

    PromotionResponse toResponse(Promotion promotion);
    //@Mapping(target = "isActive", source = "isActive")
    Promotion toEntity(PromotionRequest request);
    Promotion toEntity(@MappingTarget Promotion promotion, PromotionRequest request);
}

