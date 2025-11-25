package com.example.review.dto;

import com.example.review.enums.ReviewStatus;
import lombok.Data;

@Data
public class UpdateReviewStatusRequest {
    private ReviewStatus status;
}
