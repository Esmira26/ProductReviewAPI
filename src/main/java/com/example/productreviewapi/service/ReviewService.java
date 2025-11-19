package com.example.productreviewapi.service;

import com.example.productreviewapi.dto.ReviewRequest;
import com.example.productreviewapi.dto.ReviewResponse;
import com.example.productreviewapi.exception.ReviewAlreadyExistsException;
import com.example.productreviewapi.exception.ReviewNotFoundException;
import com.example.productreviewapi.model.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReviewService {
    void deleteReview(Long id) throws ReviewNotFoundException;
    Page<ReviewResponse> findAllReviews(int page, int size, String sortBy, String direction);
    ReviewResponse updateReview(Long id, ReviewRequest reviewRequest) throws ReviewNotFoundException;
    ReviewResponse createReview(ReviewRequest reviewRequest) throws ReviewAlreadyExistsException;
    ReviewResponse getReviewId(Long id) throws ReviewNotFoundException;
    long countReviews(Long productId);
    Double getAverageRating(Long productId);
}
