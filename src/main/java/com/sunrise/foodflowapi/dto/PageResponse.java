package com.sunrise.foodflowapi.dto;

import java.util.List;

public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElement,
        int totalPage
) {
}
