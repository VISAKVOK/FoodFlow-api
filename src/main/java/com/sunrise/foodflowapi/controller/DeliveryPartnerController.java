package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.DeliveryPartnerRequest;
import com.sunrise.foodflowapi.dto.DeliveryPartnerResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.service.DeliveryPartnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delivery-partner")
@RequiredArgsConstructor

public class DeliveryPartnerController {

    private final DeliveryPartnerService deliveryPartnerService;

    @PostMapping
    public ResponseEntity<DeliveryPartnerResponse> createdDeliveryPartner(
            @RequestBody DeliveryPartnerRequest request
            ){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(deliveryPartnerService.createdDeliveryProfile(request));
    }

    @GetMapping
    public ResponseEntity<PageResponse<DeliveryPartnerResponse>> getDeliveryPartners (
            @RequestParam(name = "Page", defaultValue = "0") int page,
            @RequestParam(name = "Size", defaultValue = "10") int size,
            @RequestParam(name = "Sort", defaultValue = "0") String sort){

        return ResponseEntity.ok(deliveryPartnerService.getAllProfile(page, size, sort));
    }

    @PutMapping("/{deliveryPartnerId}")
    public ResponseEntity<DeliveryPartnerResponse> updatedDeliveryPartner (

            @PathVariable Long deliveryPartnerId,
            @RequestBody DeliveryPartnerRequest request ){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(deliveryPartnerService.updatedDeliveryProfile(deliveryPartnerId, request));
    }
}
