package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.dto.UserRequest;
import com.sunrise.foodflowapi.dto.UserResponse;

public interface UserService {

    PageResponse<UserResponse> getAllUserProfile (int page, int size, String sort);
    UserResponse updatedUserProfile (Long userId, UserRequest request);
    UserResponse getUserById(Long userId);

}
