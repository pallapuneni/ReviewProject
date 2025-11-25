package com.example.review.service;

import com.example.review.dto.ReviewRequest;
import com.example.review.dto.ReviewResponse;
import com.example.review.entity.ReportedReview;
import com.example.review.entity.Review;
import com.example.review.enums.ReviewStatus;
import com.example.review.repository.ReportedReviewRepository;
import com.example.review.repository.ReviewRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.access.AccessDeniedException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewServiceImpl  implements  ReviewService{
    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private ReportedReviewRepository reportedReviewRepository;

    public ReviewResponse submitReview(Long userId, ReviewRequest request) {
        Review review = new Review();
        review.setUserId(userId);
        review.setHallId(request.getHallId());
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setStatus(ReviewStatus.APPROVED);
        review.setCreatedAt(LocalDateTime.now());

        Review saved = reviewRepository.save(review); // ✅ Save it to get generated ID
        return new ReviewResponse(saved);
    }

    public List<ReviewResponse> getReviews(Long hallId) {
        List<Review> reviews = reviewRepository.findByHallIdAndStatus(hallId, ReviewStatus.APPROVED);
        return reviews.stream()
                .map(ReviewResponse::new)
                .collect(Collectors.toList());
    }
    @Override
    public List<ReviewResponse> getUserReviews(Long userId) {
        List<Review> reviews = reviewRepository.findByUserId(userId);
        return reviews.stream()
                .map(ReviewResponse::new)
                .collect(Collectors.toList());
    }
    @Override
    public ReviewResponse updateReview(Long id, ReviewRequest request, Long userId) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Review not found"));

        // Check if current user is the author
        if (!review.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not the author of this review");
        }

        // Update the fields
        review.setComment(request.getComment());
        review.setRating(request.getRating());

        // Optional: reset status to PENDING if changes should be re-moderated
        review.setStatus(ReviewStatus.PENDING);

        // Save the updated review
        Review updated = reviewRepository.save(review);

        return new ReviewResponse(updated);
    }
    @Override
    public void deleteReview(Long reviewId, Long userId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new EntityNotFoundException("Review not found"));

        // ✅ Ensure only the review's author can delete
        if (!review.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not the author of this review");
        }

        reviewRepository.delete(review);
    }


    @Override
    public void reportReview(Long reviewId, Long userId) {
        // 1. Validate review exists
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new EntityNotFoundException("Review not found"));

        // 2. Prevent duplicate reports
        boolean alreadyReported = reportedReviewRepository.existsByReviewIdAndReportedByUserId(reviewId, userId);
        if (alreadyReported) {
            throw new IllegalArgumentException("You have already reported this review");
        }

        // 3. Create report
        ReportedReview report = ReportedReview.builder()
                .reviewId(reviewId)
                .reportedByUserId(userId)
                .reportedAt(LocalDateTime.now())
                .build();

        reportedReviewRepository.save(report);
    }
    @Override
    public List<ReviewResponse> getAllReviews() {
        List<Review> reviews = reviewRepository.findAll();
        return reviews.stream()
                .map(ReviewResponse::new) // or mapToResponse(review)
                .collect(Collectors.toList());
    }
    @Override
    public void updateReviewStatus(Long reviewId, ReviewStatus status) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new EntityNotFoundException("Review not found"));

        review.setStatus(status);
        reviewRepository.save(review);
    }
    @Override
    public void deleteReviewByAdmin(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new EntityNotFoundException("Review not found"));

        reviewRepository.delete(review);  // permanently deletes the review
    }
    @Override
    public Double getAverageRating(Long hallId) {
        Double avg = reviewRepository.findAverageRatingByHallId(hallId);
        return avg != null ? avg : 0.0;
    }

}


