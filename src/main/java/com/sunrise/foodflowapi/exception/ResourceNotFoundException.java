package com.sunrise.foodflowapi.exception;

import lombok.Getter;

@Getter
public class ResourceNotFoundException extends RuntimeException {

    private final Long id;
    private final String resourceName;

    public ResourceNotFoundException(String resourceName, Long id) {
        super(resourceName + "NOT FOUND with id " + id);
        this.id = id;
        this.resourceName = resourceName;
    }

}
