package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.DeliveryResponse;

public interface DeliveryService {

    DeliveryResponse createdDelivery (Long orderId);

}
