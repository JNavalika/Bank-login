package com.bank.user.service;

import com.bank.user.dto.*;
import com.bank.user.entity.User;

public interface UserService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    User getUserProfile(String email);   // ✅ new method
}
