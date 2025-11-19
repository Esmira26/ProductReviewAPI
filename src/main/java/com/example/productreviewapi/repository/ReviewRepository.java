package com.example.productreviewapi.repository;

import com.example.productreviewapi.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    long countByProductId(Long productId);

    @Query("SELECT AVG(r.rating) from Review r WHERE r.product.id = :productId")
    Double averageRating(Long productId);
}
