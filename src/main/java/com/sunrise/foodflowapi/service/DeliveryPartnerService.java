package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.DeliveryPartnerRequest;
import com.sunrise.foodflowapi.dto.DeliveryPartnerResponse;
import com.sunrise.foodflowapi.dto.PageResponse;

public interface DeliveryPartnerService {

    DeliveryPartnerResponse createdDeliveryProfile (DeliveryPartnerRequest request);
    PageResponse<DeliveryPartnerResponse> getAllProfile(int page, int size, String sort);
    DeliveryPartnerResponse updatedDeliveryProfile (Long deliveryPartnerId, DeliveryPartnerRequest request);

}
