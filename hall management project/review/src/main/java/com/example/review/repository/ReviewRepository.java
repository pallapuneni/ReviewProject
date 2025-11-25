package com.example.review.repository;

import com.example.review.entity.Review;
import com.example.review.enums.ReviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Fetch all approved reviews for a given hall
    List<Review> findByHallIdAndStatus(Long hallId, ReviewStatus status);

    // Fetch all reviews by a specific user
    List<Review> findByUserId(Long userId);

    // Explicit delete method (already provided by JpaRepository)
    void delete(Review review);

    // ✅ Custom query to get average rating for a specific hall (only APPROVED)
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.hallId = :hallId AND r.status = 'APPROVED'")
    Double findAverageRatingByHallId(@Param("hallId") Long hallId);
}
