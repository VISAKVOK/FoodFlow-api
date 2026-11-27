package com.sunrise.foodflowapi.controller;

import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.dto.PromotionRequest;
import com.sunrise.foodflowapi.dto.PromotionResponse;
import com.sunrise.foodflowapi.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/promotions")
@RequiredArgsConstructor

public class PromotionController {

    private final PromotionService promotionService;

    @GetMapping("/isActives")
    public ResponseEntity<PageResponse<PromotionResponse>> getAllActivePromotion(
            @RequestParam boolean isActive,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "0") String sort){

        return ResponseEntity.ok(promotionService.getAllActivePromotion(isActive, page, size, sort));
    }

    @GetMapping
    public ResponseEntity<PageResponse<PromotionResponse>> getAllPromotion(

            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "0") String sort){

        return ResponseEntity.ok(promotionService.getAllPromotion(page, size, sort));
    }

    @GetMapping("/restaurants/{restaurantId}")
    public ResponseEntity<List<PromotionResponse>> getAllPromotionInRestaurant
            (@PathVariable Long restaurantId){

        return ResponseEntity.ok(promotionService.getAllPromotionInRestaurant(restaurantId));
    }

    @PostMapping("/{restaurantId}")
    public ResponseEntity<PromotionResponse> createdPromotion(
            @PathVariable Long restaurantId,
            @RequestBody PromotionRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(promotionService.createdPromotion(restaurantId, request));

    }

    @PutMapping("/restaurants/{restaurantId}/promotion/{promotionId}")
    public ResponseEntity<PromotionResponse> updatedPromotion(
            @PathVariable Long restaurantId,
            @PathVariable Long promotionId,
            @RequestBody PromotionRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(promotionService.updatedPromotion(restaurantId, promotionId, request));
    }

    @DeleteMapping("/restaurants/{restaurantId}/promotion/{promotionId}")
    public ResponseEntity<Void> deletePromotion(
            @PathVariable Long restaurantId,
            @PathVariable Long promotionId){

        promotionService.deletePromotion(restaurantId, promotionId);

        return ResponseEntity.noContent().build();
    }


}
