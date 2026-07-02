package com.coffeeshop.service;

import com.coffeeshop.dto.AuthResponse;
import com.coffeeshop.dto.LoginRequest;
import com.coffeeshop.dto.RegisterRequest;
import com.coffeeshop.entity.User;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    User getCurrentUser(String email);
}

