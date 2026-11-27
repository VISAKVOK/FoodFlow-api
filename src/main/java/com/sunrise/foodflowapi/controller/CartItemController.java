package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.CartItemRequest;
import com.sunrise.foodflowapi.dto.CartItemResponse;
import com.sunrise.foodflowapi.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cartItems")
@RequiredArgsConstructor

public class CartItemController {

    private final CartItemService cartItemService;

    @GetMapping
    public ResponseEntity<List<CartItemResponse>> getMyCartItem (@RequestParam String username){

        return ResponseEntity.ok(cartItemService.getMyCartItems(username));

    }

    @PostMapping
    public ResponseEntity<CartItemResponse> createdCartItem (
            @RequestParam String usernames,
            @Valid @RequestBody CartItemRequest request){

        return ResponseEntity.ok(cartItemService.createdCartItem( usernames, request));
    }

    @PutMapping("/{cartItemId}")
    public ResponseEntity<CartItemResponse> updatedCartItem(
            @Valid @PathVariable Long cartItemId,
            @RequestBody CartItemRequest request){

        return ResponseEntity.ok(cartItemService.updatedCartItem(cartItemId, request));
    }

    @DeleteMapping("/{cartItemId}")
    public void deletedCartItem(@PathVariable Long cartItemId){

         cartItemService.removedCartItem(cartItemId);
    }

}
