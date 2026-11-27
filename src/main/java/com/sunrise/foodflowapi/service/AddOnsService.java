package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.ItemAddOnsRequest;
import com.sunrise.foodflowapi.dto.ItemAddOnsResponse;

import java.util.List;

public interface AddOnsService {

    List<ItemAddOnsResponse> getAddOnsByItemId (Long itemId);
    ItemAddOnsResponse createdAddOnsSpecificItem (Long menuItemId, ItemAddOnsRequest request);
    ItemAddOnsResponse updatedAddOnSpecificItem (Long menuItemId, Long addOnId, ItemAddOnsRequest request);


}
