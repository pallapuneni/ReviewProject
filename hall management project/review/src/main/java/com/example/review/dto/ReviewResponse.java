package com.example.review.dto;

import com.example.review.entity.Review;
import com.example.review.enums.ReviewStatus;

/**
 * DTO for exposing Review data to clients
 */
public class ReviewResponse {
    private Long id;
    private Long hallId;
    private Long userId;
    private int rating;
    private String comment;
    private ReviewStatus status;

    public ReviewResponse() {}

    /**
     * Constructs ReviewResponse from Review entity.
     * Ensures ID is mapped correctly (use only after saving entity).
     */
    public ReviewResponse(Review review) {
        this.id = review.getId(); // This will be non-null if entity was saved
        this.userId = review.getUserId();
        this.hallId = review.getHallId();
        this.rating = review.getRating();
        this.comment = review.getComment();
        this.status = review.getStatus();
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getHallId() {
        return hallId;
    }

    public void setHallId(Long hallId) {
        this.hallId = hallId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public ReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ReviewStatus status) {
        this.status = status;
    }
}
