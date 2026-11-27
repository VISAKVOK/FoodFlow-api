package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.AddressRequest;
import com.sunrise.foodflowapi.dto.AddressResponse;
import com.sunrise.foodflowapi.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    @Mapping(target = "addressIds", source = "addressId")
    AddressResponse toResponse(Address address);
    Address toEntity(AddressRequest request);
    Address toEntity(@MappingTarget Address address, AddressRequest request);

}
