package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.dto.UserRequest;
import com.sunrise.foodflowapi.dto.UserResponse;
import com.sunrise.foodflowapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor

public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<PageResponse<UserResponse>> getAllUserProfile (
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "0") String sort
    ){

        return ResponseEntity.ok(userService.getAllUserProfile(page, size, sort));
    }

    @GetMapping("/me/{userId}")
    public ResponseEntity<UserResponse> getUserById (@PathVariable Long userId){

        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @PutMapping("/{userId}/me")
    public ResponseEntity<UserResponse> updatedUserProfile (
            @PathVariable Long userId,
            @RequestBody UserRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.updatedUserProfile(userId, request));
    }

}

