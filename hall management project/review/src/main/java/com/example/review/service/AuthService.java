package com.example.review.service;

import com.example.review.dto.AuthRequest;
import com.example.review.dto.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest request);
}
