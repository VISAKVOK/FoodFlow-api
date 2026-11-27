package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.ItemAddOnsRequest;
import com.sunrise.foodflowapi.dto.ItemAddOnsResponse;
import com.sunrise.foodflowapi.service.AddOnsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addons")
@RequiredArgsConstructor

public class AddOnsController {

    private final AddOnsService addOnsService;

    @GetMapping("/{itemId}/addon")
    public ResponseEntity<List<ItemAddOnsResponse>> getAddOnItems (@PathVariable Long itemId){

        return ResponseEntity.ok(addOnsService.getAddOnsByItemId(itemId));
    }

    @PostMapping("/{menuItemId}/addon")
    public ResponseEntity<ItemAddOnsResponse> createdAddOnSpecificItem(
            @PathVariable Long menuItemId,
            @RequestBody ItemAddOnsRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(addOnsService.createdAddOnsSpecificItem(menuItemId, request));
    }

    @PutMapping("/{menuItemId}/addon/{addOnId}")
    public ResponseEntity<ItemAddOnsResponse> updatedAddOnSpecificItem (
            @PathVariable Long menuItemId,
            @PathVariable Long addOnId,
            @RequestBody ItemAddOnsRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(addOnsService.updatedAddOnSpecificItem(menuItemId, addOnId, request));
    }
}
