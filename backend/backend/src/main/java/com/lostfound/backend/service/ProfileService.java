package com.lostfound.backend.service;

import com.lostfound.backend.dto.ChangePasswordRequest;
import com.lostfound.backend.dto.UpdateProfileRequest;
import com.lostfound.backend.model.User;
import com.lostfound.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class ProfileService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public User getProfile(String userId) {

        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    public User updateProfile(
            String userId,
            UpdateProfileRequest request
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setFullName(request.getFullName());

        user.setPhone(request.getPhone());

        user.setProfileImage(
                request.getProfileImage()
        );

        user.setLocation(request.getLocation());

        return userRepository.save(user);
    }

    public String changePassword(
            ChangePasswordRequest request
    ) {

        User user = userRepository.findById(
                        request.getUserId()
                )
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        boolean matches =
                passwordEncoder.matches(
                        request.getOldPassword(),
                        user.getPassword()
                );

        if (!matches) {
            throw new RuntimeException(
                    "Old password incorrect"
            );
        }

        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()
                )
        );

        userRepository.save(user);

        return "Password changed successfully";
    }

    public String deleteAccount(String userId) {

        userRepository.deleteById(userId);

        return "Account deleted successfully";
    }
}