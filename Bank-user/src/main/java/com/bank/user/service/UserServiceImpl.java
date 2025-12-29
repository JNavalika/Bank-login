package com.bank.user.service;

import com.bank.user.dto.AuthResponse;
import com.bank.user.dto.LoginRequest;
import com.bank.user.dto.RegisterRequest;
import com.bank.user.entity.User;
import com.bank.user.exception.InvalidCredentialsException;
import com.bank.user.exception.UserAlreadyExistsException;
import com.bank.user.exception.UserNotFoundException;
import com.bank.user.repository.UserRepository;
import com.bank.user.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // -------------------- REGISTER --------------------
    @Override
    public AuthResponse register(RegisterRequest request) {
        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered");
        }

        // Build user entity
        User user = User.builder()
                .fullName(request.getFullName())
                .dob(request.getDob())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .residentialAddress(request.getResidentialAddress())
                .preferredAccount(request.getPreferredAccount())
                .idType(request.getIdType())
                .idNumber(request.getIdNumber())
                .occupation(request.getOccupation())
                .registrationDate(LocalDate.now())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        // Save user
        userRepository.save(user);

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(token, "Registration successful");
    }

    // -------------------- LOGIN --------------------
    @Override
    public AuthResponse login(LoginRequest request) {
        // Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Check password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(token, "Login successful");
    }

    // -------------------- GET PROFILE --------------------
    @Override
    public User getUserProfile(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
    }
}
