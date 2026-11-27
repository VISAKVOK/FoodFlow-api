package com.sunrise.foodflowapi.mapping;

import com.sunrise.foodflowapi.dto.ReviewsRequest;
import com.sunrise.foodflowapi.dto.ReviewsResponse;
import com.sunrise.foodflowapi.entity.Reviews;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReviewsMapper {

    ReviewsResponse toResponse(Reviews reviews);
    Reviews toEntity(ReviewsRequest request);

}
