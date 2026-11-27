package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.DeliveryPartnerRequest;
import com.sunrise.foodflowapi.dto.DeliveryPartnerResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.entity.AppUser;
import com.sunrise.foodflowapi.entity.DeliveryPartners;
import com.sunrise.foodflowapi.enums.Role;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.exception.WrongRoleException;
import com.sunrise.foodflowapi.mapping.DeliveryPartnerMapper;
import com.sunrise.foodflowapi.repository.DeliveryPartnerRepository;
import com.sunrise.foodflowapi.repository.UserRepository;
import com.sunrise.foodflowapi.service.DeliveryPartnerService;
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

public class DeliveryPartnerServiceIMPL implements DeliveryPartnerService {

    private final DeliveryPartnerRepository deliveryPartnerRepository;
    private final DeliveryPartnerMapper deliveryPartnerMapper;
    private final UserRepository userRepository;
    public static final Set<String> SORTABLE = Set.of("vehicleTypes", "vehicleName");
    public static final int MAX_SIZE = 50;

    @Override
    public DeliveryPartnerResponse createdDeliveryProfile(DeliveryPartnerRequest request) {

        AppUser appUser = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User ", request.userId()));

        if (appUser.getRole().equals(Role.DRIVER)){
            throw new WrongRoleException("Role should be Driver!");
        }

        DeliveryPartners deliveryPartners = deliveryPartnerMapper.toEntity(request);
        deliveryPartners.setUser(appUser);
        DeliveryPartners savedDeliveryProfile =  deliveryPartnerRepository.save(deliveryPartners);

        return deliveryPartnerMapper.toResponse(savedDeliveryProfile);
    }

    @Override
    public PageResponse<DeliveryPartnerResponse> getAllProfile(int page, int size, String sort) {

        String sortFiled = SORTABLE.contains(sort) ? sort : "deliveryPartnerId";
        int maxSize = Math.min(size, MAX_SIZE);

        Pageable pageable = PageRequest.of(page, maxSize, Sort.by(sortFiled));

        Page<DeliveryPartners> partnersPage = deliveryPartnerRepository.findAll(pageable);

        List<DeliveryPartnerResponse> content = partnersPage
                .getContent()
                .stream()
                .map(deliveryPartnerMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                partnersPage.getSize(),
                partnersPage.getNumber(),
                partnersPage.getTotalElements(),
                partnersPage.getTotalPages()
        );
    }

    @Override
    public DeliveryPartnerResponse updatedDeliveryProfile(Long deliveryPartnerId, DeliveryPartnerRequest request) {

        DeliveryPartners deliveryPartners = deliveryPartnerRepository.findById(deliveryPartnerId)
                .orElseThrow(() -> new ResourceNotFoundException("DeliveryPartner ", deliveryPartnerId));

        deliveryPartnerMapper.toEntity(deliveryPartners, request);

        DeliveryPartners savedDeliveryPartners = deliveryPartnerRepository.save(deliveryPartners);

        return deliveryPartnerMapper.toResponse(savedDeliveryPartners);
    }
}
