package com.example.productreviewapi.controller;

import com.example.productreviewapi.dto.ReviewRequest;
import com.example.productreviewapi.dto.ReviewResponse;
import com.example.productreviewapi.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @Operation(summary = "Yeni review yaratmaq", description = "Yeni bir review yaradır.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Uğurla yaradıldı"),
            @ApiResponse(responseCode = "400", description = "Yanlış müraciət (Validasiya xətası)"),
            @ApiResponse(responseCode = "500", description = "Server xətası")
    })
    @PostMapping
    public ResponseEntity<ReviewResponse> createReview(@RequestBody ReviewRequest reviewRequest) {
        ReviewResponse review = reviewService.createReview(reviewRequest);
        return new ResponseEntity<>(review, HttpStatus.CREATED);
    }


    @Operation(summary = "Review ID ilə tapmaq", description = "Verilən ID-yə əsasən review məlumatını qaytarır.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Review tapıldı"),
            @ApiResponse(responseCode = "404", description = "Review tapılmadı"),
            @ApiResponse(responseCode = "500", description = "Server xətası")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponse> findReviewById(@PathVariable Long id){
        ReviewResponse review = reviewService.getReviewId(id);
        return ResponseEntity.ok(review);
    }


    @Operation(summary = "Bütün reviewləri gətirmək", description = "Bütün review siyahısını qaytarır.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Uğurlu cavab"),
            @ApiResponse(responseCode = "204", description = "Heç bir review tapılmadı"),
            @ApiResponse(responseCode = "500", description = "Server xətası")
    })
    @GetMapping
    public ResponseEntity<Page<ReviewResponse>> findAllReviews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ){
        return ResponseEntity.ok(reviewService.findAllReviews(page, size, sortBy, direction));
    }


    @Operation(summary = "Review məlumatını yeniləmək", description = "Verilən ID-yə əsasən review məlumatını yeniləyir.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Review uğurla yeniləndi"),
            @ApiResponse(responseCode = "400", description = "Yanlış müraciət (Validasiya xətası)"),
            @ApiResponse(responseCode = "404", description = "Review tapılmadı"),
            @ApiResponse(responseCode = "500", description = "Server xətası")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponse> updateReview(
            @PathVariable Long id,
            @Valid @RequestBody ReviewRequest reviewRequest
    ){
        ReviewResponse updatedReview = reviewService.updateReview(id, reviewRequest);
        return ResponseEntity.ok(updatedReview);
    }


    @Operation(summary = "Review silmək", description = "Verilən ID-yə əsasən review məlumatını silir.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id){
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Review sayını tapmaq", description = "Verilən ID-yə əsasən review sayını tapır.")
    @GetMapping("/count/{productId}")
    public ResponseEntity<Long> countReview(@PathVariable Long productId){
        long count = reviewService.countReviews(productId);
        return ResponseEntity.ok(count);
    }

    @Operation(summary = "Orta ratingi tapmaq", description = "Verilən məhsul ID-yə əsasən orta reytinqi qaytarır.")
    @GetMapping("/average/{productId}")
    public ResponseEntity<Double> getAverageRating(@PathVariable Long productId){
        Double avarage = reviewService.getAverageRating(productId);
        return ResponseEntity.ok(avarage);
    }
}
