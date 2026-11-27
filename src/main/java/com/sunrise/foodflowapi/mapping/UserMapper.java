package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.UserRequest;
import com.sunrise.foodflowapi.dto.UserResponse;
import com.sunrise.foodflowapi.entity.AppUser;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(AppUser appUser);
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "userId", ignore = true)
    AppUser toEntity(UserRequest request);
    AppUser toEntity(@MappingTarget AppUser user, UserRequest request);

}
