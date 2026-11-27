package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.dto.UserRequest;
import com.sunrise.foodflowapi.dto.UserResponse;
import com.sunrise.foodflowapi.entity.AppUser;
import com.sunrise.foodflowapi.exception.NotFoundException;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.UserMapper;
import com.sunrise.foodflowapi.repository.UserRepository;
import com.sunrise.foodflowapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class UserServiceIMPL implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    public static final Set<String> SORTABLE = Set.of("name", "userName");
    public static final int MAX_SIZE = 50;

    @Override
    public PageResponse<UserResponse> getAllUserProfile(int page, int size, String sort) {

        if (userRepository.findAll().isEmpty()){
            throw new NotFoundException("User");
        }

        String sortField = SORTABLE.contains(sort) ? sort : "userId";
        int maxSize = Math.min(size, MAX_SIZE);

        Pageable pageable = PageRequest.of(page, maxSize, Sort.by(sortField));

        Page<AppUser> userPage = userRepository.findAll(pageable);

        List<UserResponse> content = userPage.getContent()
                .stream().map(userMapper::toResponse).toList();

        return new PageResponse<>(
                content,
                userPage.getNumber(),
                userPage.getSize(),
                userPage.getTotalElements(),
                userPage.getTotalPages());
    }

    @Override
    public UserResponse updatedUserProfile(Long userId, UserRequest request) {

        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User ", userId));

        userMapper.toEntity(user, request);

        AppUser savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse getUserById(Long userId) {

        AppUser appUser = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User ", userId ));

        return userMapper.toResponse(appUser);
    }
}
