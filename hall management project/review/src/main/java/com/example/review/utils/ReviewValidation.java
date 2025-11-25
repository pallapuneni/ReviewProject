package com.example.review.utils;

import com.example.review.dto.ReviewRequest;
import org.springframework.stereotype.Component;

@Component
public class ReviewValidation {
    public void validate(ReviewRequest request) {
        if (request.getRating() < 1 || request.getRating() > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        if (request.getComment().length() > 500) {
            throw new IllegalArgumentException("Comment too long");
        }
    }
}