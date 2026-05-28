package com.lostfound.backend.service;

import com.lostfound.backend.dto.LoginRequest;
import com.lostfound.backend.dto.RegisterRequest;
import com.lostfound.backend.model.User;
import com.lostfound.backend.repository.UserRepository;
import com.lostfound.backend.security.JwtUtil;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(
                        passwordEncoder.encode(request.getPassword())
                )
                .location(request.getLocation())
                .role("USER")
                .isVerified(false)
                .createdAt(new Date())
                .build();

        userRepository.save(user);

        return "User Registered Successfully";
    }

    public Map<String, String> login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!user.isVerified()) {

            throw new RuntimeException(
                    "Please verify OTP first"
            );
        }

        boolean matches = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!matches) {
            throw new RuntimeException("Invalid Password");
        }

        return Map.of(
                "token",
                jwtUtil.generateToken(user.getEmail()),

                "userId",
                user.getId(),

                "role",
                user.getRole()
        );
    }
}