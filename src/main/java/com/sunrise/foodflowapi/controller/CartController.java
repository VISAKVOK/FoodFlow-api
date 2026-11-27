package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.CartRequest;
import com.sunrise.foodflowapi.dto.CartResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
@RequiredArgsConstructor

public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<PageResponse<CartResponse>> getAllCart(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "0") String sort

    ){

        return ResponseEntity.ok(cartService.getAllCart(page, size, sort));
    }

    @PostMapping
    public ResponseEntity<CartResponse> createdCart(@Valid @RequestBody CartRequest request){

        return ResponseEntity.status(HttpStatus.CREATED).body(cartService.createdCart(request));
    }

    @DeleteMapping
    public ResponseEntity<Void> clearMyCart (@RequestParam String username){

        cartService.clearMyCart(username);

        return ResponseEntity.noContent().build();
    }
}
