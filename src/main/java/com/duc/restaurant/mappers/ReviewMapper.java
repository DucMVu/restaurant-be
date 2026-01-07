package com.duc.restaurant.mappers;

import com.duc.restaurant.domain.ReviewCreateUpdateRequest;
import com.duc.restaurant.domain.dtos.ReviewCreateUpdateRequestDto;
import com.duc.restaurant.domain.dtos.ReviewDto;
import com.duc.restaurant.domain.entities.Review;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReviewMapper {

    ReviewCreateUpdateRequest toReviewCreateUpdateRequest(ReviewCreateUpdateRequestDto dto);

    ReviewDto toDto(Review review);
}
