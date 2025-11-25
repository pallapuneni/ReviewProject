package com.example.review.controller;

import com.example.review.dto.ReviewRequest;
import com.example.review.dto.ReviewResponse;
import com.example.review.entity.ReportedReview;
import com.example.review.repository.ReportedReviewRepository;
import com.example.review.service.ReviewService;
import com.example.review.utils.ReviewValidation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private ReviewValidation validator;

    @Autowired
    private ReportedReviewRepository reportedReviewRepository;


    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ReviewResponse> submitReview(@RequestBody ReviewRequest request, @RequestParam Long userId) {
        validator.validate(request);
        ReviewResponse response = reviewService.submitReview(userId, request);
        return ResponseEntity.ok(response);
    }



    @GetMapping("/hall/{hallId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<ReviewResponse> getReviews(@PathVariable Long hallId) {
        return reviewService.getReviews(hallId);
    }



    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<ReviewResponse> getUserReviews(@PathVariable Long userId) {
        return reviewService.getUserReviews(userId);
    }



    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ReviewResponse> updateReview(
            @PathVariable Long id,
            @RequestBody ReviewRequest request,
            @RequestParam Long userId
    ) {
        ReviewResponse response = reviewService.updateReview(id, request, userId);
        return ResponseEntity.ok(response);
    }



    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<String> deleteReview(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {
        reviewService.deleteReview(id, userId);
        return ResponseEntity.ok("Review deleted successfully.");
    }




    @PostMapping("/{id}/report")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<String> reportReview(@PathVariable Long id, @RequestParam Long userId) {
        reviewService.reportReview(id, userId);
        return ResponseEntity.ok("Review reported successfully.");
    }

    // ✅ NEW: Get average rating for a hall


    @GetMapping("/hall/{hallId}/average-rating")
    public ResponseEntity<Double> getAverageRatingForAll(@PathVariable Long hallId) {
        Double average = reviewService.getAverageRating(hallId);
        return ResponseEntity.ok(average != null ? average : 0.0);
    }
}
