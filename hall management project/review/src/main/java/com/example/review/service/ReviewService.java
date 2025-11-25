package com.example.review.service;

import com.example.review.dto.ReviewRequest;
import com.example.review.dto.ReviewResponse;
import com.example.review.enums.ReviewStatus;

import java.util.List;

public interface ReviewService {
    ReviewResponse submitReview(Long userId, ReviewRequest request);
    List<ReviewResponse> getReviews(Long hallId);
    List<ReviewResponse> getUserReviews(Long userId);
    ReviewResponse updateReview(Long id, ReviewRequest request, Long userId);
    void deleteReview(Long reviewId, Long userId);
    void reportReview(Long reviewId, Long userId);
    List<ReviewResponse> getAllReviews();
    void updateReviewStatus(Long reviewId, ReviewStatus status);
    void deleteReviewByAdmin(Long reviewId);

    // ✅ Added this method to support average rating feature
    Double getAverageRating(Long hallId);
}
