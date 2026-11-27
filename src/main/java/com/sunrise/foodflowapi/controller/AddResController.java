package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.AddressRequest;
import com.sunrise.foodflowapi.dto.AddressResponse;
import com.sunrise.foodflowapi.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor

public class AddResController {

    private final AddressService addressService;

    @GetMapping
    public ResponseEntity<List<AddressResponse>> getAddressByUserName(@RequestParam String username){

        return ResponseEntity.ok(addressService.getAddressByUserName(username));
    }

    @PostMapping
    public ResponseEntity<AddressResponse> createdAddress(
            @RequestParam String username,
            @RequestBody AddressRequest request
            ){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(addressService.createdAddress(username, request));
    }

    @PutMapping("/addressId/{addressId}/usernames")
    public ResponseEntity<AddressResponse> updatedAddress(
            @RequestParam String username,
            @PathVariable Long addressId,
            @RequestBody AddressRequest request
    ){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(addressService.updatedAddress(username, addressId, request));
    }

    @DeleteMapping("/addressId/{addressId}/usernames")
    public ResponseEntity<Void> deletedAddress(
            @RequestParam String username,
            @PathVariable Long addressId
    ){
        addressService.deletedAddress(username, addressId);

        return ResponseEntity.noContent().build();
    }

}
