package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.AddressRequest;
import com.sunrise.foodflowapi.dto.AddressResponse;
import com.sunrise.foodflowapi.dto.PageResponse;

import java.util.List;

public interface AddressService {

    List<AddressResponse> getAddressByUserName(String username);
    AddressResponse createdAddress (String username, AddressRequest request);
    AddressResponse updatedAddress (String username, Long addressId, AddressRequest request);
    void deletedAddress (String username, Long addressId);

}
