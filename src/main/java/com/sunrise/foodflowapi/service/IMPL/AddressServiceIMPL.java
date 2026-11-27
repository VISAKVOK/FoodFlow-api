package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.AddressRequest;
import com.sunrise.foodflowapi.dto.AddressResponse;
import com.sunrise.foodflowapi.entity.Address;
import com.sunrise.foodflowapi.entity.AppUser;
import com.sunrise.foodflowapi.exception.NotFoundException;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.AddressMapper;
import com.sunrise.foodflowapi.repository.UserRepository;
import com.sunrise.foodflowapi.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class AddressServiceIMPL implements AddressService {

    private final UserRepository userRepository;
    private final AddressMapper addressMapper;
    public static final Set<String> SORTABLE = Set.of("addressName");
    public static final int MAX_SIZE = 50;

    @Override
    public List<AddressResponse> getAddressByUserName(String username) {

        AppUser user = userRepository.findByUserNames(username)
                .orElseThrow(() -> new NotFoundException("User"));

        return user.getAddresses()
                .stream()
                .map(addressMapper::toResponse)
                .toList();
    }

    @Override
    public AddressResponse createdAddress(String username, AddressRequest request) {

        AppUser user = userRepository.findByUserNames(username)
                .orElseThrow(() -> new NotFoundException("User"));

        Address address = addressMapper.toEntity(request);
        user.addAddress(address);

        userRepository.save(user);

        return addressMapper.toResponse(address);
    }

    @Override
    public AddressResponse updatedAddress(String username, Long addressId, AddressRequest request) {

        AppUser user = userRepository.findByUserNames(username)
                .orElseThrow(() -> new NotFoundException("User"));

        Address address = userRepository.findByAddressesAddressId(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address ", addressId));

        addressMapper.toEntity(address, request);
        user.addAddress(address);
        userRepository.save(user);

        return addressMapper.toResponse(address);
    }

    @Override
    public void deletedAddress(String username, Long addressId) {
        AppUser user = userRepository.findByUserNames(username)
                .orElseThrow(() -> new NotFoundException("User"));

        Address address = user.getAddresses()
                .stream()
                .filter(addresses -> addresses.getAddressId().equals(addressId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Address ", addressId));

        user.removedAddress(address);

        userRepository.save(user);

    }
}
