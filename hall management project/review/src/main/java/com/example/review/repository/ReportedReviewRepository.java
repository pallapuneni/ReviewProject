package com.example.review.repository;

import com.example.review.entity.ReportedReview;
import com.example.review.entity.Review;
import com.example.review.enums.ReviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface ReportedReviewRepository extends JpaRepository<ReportedReview, Long> {
    boolean existsByReviewIdAndReportedByUserId(Long reviewId, Long reportedByUserId);


}