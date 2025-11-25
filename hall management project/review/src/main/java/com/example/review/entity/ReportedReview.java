package com.example.review.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "ReportedReview")
@Builder
public class ReportedReview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long reviewId;
    private Long reportedByUserId;

    @Column(nullable = false)
    private LocalDateTime reportedAt;
}