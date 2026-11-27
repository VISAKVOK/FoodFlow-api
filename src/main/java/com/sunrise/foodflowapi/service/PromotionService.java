package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.dto.PromotionRequest;
import com.sunrise.foodflowapi.dto.PromotionResponse;

import java.util.List;

public interface PromotionService {

    PageResponse<PromotionResponse> getAllActivePromotion(boolean isActive, int page, int size, String sort);
    PageResponse<PromotionResponse> getAllPromotion(int page, int size, String sort);
    List<PromotionResponse> getAllPromotionInRestaurant(Long restaurant);
    PromotionResponse createdPromotion(Long restaurantId, PromotionRequest request);
    PromotionResponse updatedPromotion(Long restaurantId, Long promotionId, PromotionRequest request);
    void deletePromotion(Long restaurantId, Long promotionId);

}
