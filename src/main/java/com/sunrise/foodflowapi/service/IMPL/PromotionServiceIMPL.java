package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.entity.Promotion;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.dto.PromotionRequest;
import com.sunrise.foodflowapi.dto.PromotionResponse;
import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.PromotionMapper;
import com.sunrise.foodflowapi.repository.PromotionRepository;
import com.sunrise.foodflowapi.repository.RestaurantRepository;
import com.sunrise.foodflowapi.service.PromotionService;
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

public class PromotionServiceIMPL implements PromotionService {

    private final PromotionRepository promotionRepository;
    private final PromotionMapper promotionMapper;
    private final RestaurantRepository restaurantRepository;
    public Set<String> SORTABLE = Set.of("startDate", "endDate", "isActive");
    public int MAX_SIZE = 50;

    @Override
    public PageResponse<PromotionResponse> getAllActivePromotion(boolean isActive, int page, int size, String sort) {

        String sortFiled = SORTABLE.contains(sort) ? sort : "promotionId";
        int maxSize = Math.min(size, MAX_SIZE);

        Pageable pageable = PageRequest.of(page, maxSize, Sort.by(sortFiled));

        Page<Promotion> promotionPage = promotionRepository.findAllByActive(isActive, pageable);

        List<PromotionResponse> content = promotionPage
                .getContent()
                .stream()
                .map(promotionMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                promotionPage.getSize(),
                promotionPage.getNumber(),
                promotionPage.getTotalElements(),
                promotionPage.getTotalPages()
        );
    }

    @Override
    public PageResponse<PromotionResponse> getAllPromotion(int page, int size, String sort) {

        String sortFiled = SORTABLE.contains(sort) ? sort : "promotionId";
        int maxSize = Math.min(size, MAX_SIZE);

        Pageable pageable = PageRequest.of(page, maxSize, Sort.by(sortFiled));

        Page<Promotion> promotionPage = promotionRepository.findAll(pageable);

        List<PromotionResponse> content = promotionPage
                .getContent()
                .stream()
                .map(promotionMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                promotionPage.getSize(),
                promotionPage.getNumber(),
                promotionPage.getTotalElements(),
                promotionPage.getTotalPages());
    }

    @Override
    public List<PromotionResponse> getAllPromotionInRestaurant(Long restaurantId) {

        if (!restaurantRepository.existsById(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant", restaurantId);
        }

        return promotionRepository.findAllPromotionByRestaurantRestaurantId(restaurantId)
                .stream().map(promotionMapper::toResponse).toList();
    }

    @Override
    public PromotionResponse createdPromotion(Long restaurantId, PromotionRequest request) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant", restaurantId));

        Promotion promotion = promotionMapper.toEntity(request);

        promotion.setRestaurant(restaurant);

        Promotion savedPromotion = promotionRepository.save(promotion);

        return promotionMapper.toResponse(savedPromotion);
    }

    @Override
    public PromotionResponse updatedPromotion(Long restaurantId, Long promotionId, PromotionRequest request) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", restaurantId));

        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException("Promotion", promotionId));

        if (!promotion.getRestaurant().getRestaurantId().equals(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant didn't belong ", restaurantId);
        }

        promotionMapper.toEntity(promotion, request);

        promotion.setRestaurant(restaurant);

        Promotion updatedPromotion = promotionRepository.save(promotion);

        return promotionMapper.toResponse(updatedPromotion);
    }

    @Override
    public void deletePromotion(Long restaurantId, Long promotionId) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", restaurantId));

        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException("Promotion", promotionId));

        if (!promotion.getRestaurant().getRestaurantId().equals(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant didn't belong ", restaurantId);
        }

        promotionRepository.delete(promotion);
    }
}
