package com.example.productreviewapi.service.impl;

import com.example.productreviewapi.dto.ReviewRequest;
import com.example.productreviewapi.dto.ReviewResponse;
import com.example.productreviewapi.exception.ProductNotFoundException;
import com.example.productreviewapi.exception.ReviewAlreadyExistsException;
import com.example.productreviewapi.exception.ReviewNotFoundException;
import com.example.productreviewapi.mapper.ReviewMapper;
import com.example.productreviewapi.model.Product;
import com.example.productreviewapi.model.Review;
import com.example.productreviewapi.repository.ProductRepository;
import com.example.productreviewapi.repository.ReviewRepository;
import com.example.productreviewapi.service.ReviewService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository  reviewRepository;
    private final ReviewMapper reviewMapper;
    private final ProductRepository productRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, ReviewMapper reviewMapper, ProductRepository productRepository) {
        this.reviewRepository = reviewRepository;
        this.reviewMapper = reviewMapper;
        this.productRepository = productRepository;
    }


    @Override
    public void deleteReview(Long id) throws ReviewNotFoundException {
        Review reviewId = findReviewId(id);
        reviewRepository.delete(reviewId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ReviewResponse> findAllReviews(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return reviewRepository.findAll(pageable)
                .map(reviewMapper::toDto);
    }

    @Override
    @Transactional
    public ReviewResponse updateReview(Long id, ReviewRequest reviewRequest) throws ReviewNotFoundException {

        Product product = productRepository.findById(reviewRequest.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product with id " + reviewRequest.getProductId() + " not found"));

        Review review = findReviewId(id);
        review.setProduct(product);
        reviewMapper.updateReviewFromRequest(reviewRequest, review);
        reviewRepository.save(review);
        return reviewMapper.toDto(review);
    }

    @Override
    @Transactional
    public ReviewResponse createReview(ReviewRequest reviewRequest){

        Product product = productRepository.findById(reviewRequest.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product with id " + reviewRequest.getProductId() + " not found"));

        Review review = reviewMapper.toEntity(reviewRequest);
        review.setProduct(product);
        reviewRepository.save(review);
        return reviewMapper.toDto(review);
    }

    @Override
    @Transactional(readOnly = true)
    public ReviewResponse getReviewId(Long id) throws ReviewNotFoundException {
        Review review = findReviewId(id);
        return reviewMapper.toDto(review);
    }

    private Review findReviewId(Long id){
        return reviewRepository.findById(id)
                .orElseThrow(() -> new ReviewNotFoundException("Review with id " + id + " not found"));
    }

    public long countReviews(Long productId){
        return reviewRepository.countByProductId(productId);
    }

    public Double getAverageRating(Long productId){
        return reviewRepository.averageRating(productId);
    }
}
