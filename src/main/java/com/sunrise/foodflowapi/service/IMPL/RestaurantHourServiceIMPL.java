package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.RestaurantHourRequest;
import com.sunrise.foodflowapi.dto.RestaurantHourResponse;
import com.sunrise.foodflowapi.entity.Restaurant;
import com.sunrise.foodflowapi.entity.RestaurantHours;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.RestaurantHourMapper;
import com.sunrise.foodflowapi.repository.RestaurantHourRepository;
import com.sunrise.foodflowapi.repository.RestaurantRepository;
import com.sunrise.foodflowapi.service.RestaurantHourService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class RestaurantHourServiceIMPL implements RestaurantHourService {

    private final RestaurantHourRepository restaurantHourRepository;
    private final RestaurantRepository restaurantRepository;
    private final RestaurantHourMapper restaurantHourMapper;

    @Override
    public List<RestaurantHourResponse> getRestaurantHourByRestaurant(Long restaurantId) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(()-> new ResourceNotFoundException("restaurant", restaurantId));

        return restaurantHourRepository.findByRestaurant(restaurant)
                .stream().map(restaurantHourMapper::toResponse).toList();
    }

    //Update letter Error
    @Transactional
    @Override
    public List<RestaurantHourResponse> updatedRestaurantHour(Long restaurantId, List<RestaurantHourRequest> request) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(()-> new ResourceNotFoundException("restaurant", restaurantId));

        restaurantHourRepository.deleteByRestaurant(restaurant);

        List<RestaurantHours> hoursList = request.stream()
                .map(requests ->  restaurantHourMapper.toEntity(requests, restaurant)).toList();

        restaurantHourRepository.saveAll(hoursList);

        return hoursList.stream().map(restaurantHourMapper::toResponse).toList();
    }
}
