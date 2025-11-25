package com.example.review.controller;

import com.example.review.dto.ReviewResponse;
import com.example.review.dto.UpdateReviewStatusRequest;

import com.example.review.repository.ReviewRepository;
import com.example.review.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/reviews")
@PreAuthorize("hasRole('ADMIN')")
//PreAuthorize("hasRole('ADMIN')")
public class AdminReviewController {
    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private ReviewService reviewService;

    @GetMapping
   public List<ReviewResponse> getAllReviews(){
        return reviewService.getAllReviews();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateReviewStatus(@PathVariable Long id,
                                                     @RequestBody UpdateReviewStatusRequest request) {
        reviewService.updateReviewStatus(id, request.getStatus());
        return ResponseEntity.ok("Review status updated to " + request.getStatus());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReviewByAdmin(@PathVariable Long id) {
        reviewService.deleteReviewByAdmin(id);
        return ResponseEntity.ok("Review deleted by admin.");
    }
}
