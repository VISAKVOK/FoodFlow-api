package com.sunrise.foodflowapi.repository;

import com.sunrise.foodflowapi.entity.Address;
import com.sunrise.foodflowapi.entity.AppUser;
import com.sunrise.foodflowapi.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUserNames(String userNames);
    Optional<Address> findByAddressesAddressId(Long addressesAddressId);

    boolean existsByEmail(String email);
    Optional<AppUser> findByEmail(String email);


}
