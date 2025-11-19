package com.example.productreviewapi.mapper;

import com.example.productreviewapi.dto.ReviewRequest;
import com.example.productreviewapi.dto.ReviewResponse;
import com.example.productreviewapi.model.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    @Mapping(target = "product.id", source = "productId")
    @Mapping(target = "id", ignore = true)
    Review toEntity(ReviewRequest reviewRequest);

    @Mapping(source = "product.id", target = "productId")
    ReviewResponse toDto(Review review);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "id", ignore = true)
    void updateReviewFromRequest(ReviewRequest reviewRequest, @MappingTarget Review review);
}
