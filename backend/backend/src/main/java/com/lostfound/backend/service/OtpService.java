package com.lostfound.backend.service;

import com.lostfound.backend.dto.VerifyOtpRequest;
import com.lostfound.backend.model.Otp;
import com.lostfound.backend.model.User;
import com.lostfound.backend.repository.OtpRepository;
import com.lostfound.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Random;

@Service
@RequiredArgsConstructor

public class OtpService {

    private final OtpRepository otpRepository;

    private final EmailService emailService;

    private final UserRepository userRepository;

    public String sendOtp(String email) {

        String otp =
                String.valueOf(
                        100000 +
                                new Random().nextInt(900000)
                );

        Otp otpEntity =
                Otp.builder()

                        .email(email)

                        .otp(otp)

                        .createdAt(new Date())

                        .build();

        otpRepository.save(otpEntity);

        emailService.sendOtpEmail(email, otp);

        return "OTP sent successfully";
    }

    public String verifyOtp(
            VerifyOtpRequest request
    ) {

        Otp otp = otpRepository.findByEmail(
                        request.getEmail()
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "OTP not found"
                        ));

        if (!otp.getOtp().equals(
                request.getOtp()
        )) {

            throw new RuntimeException(
                    "Invalid OTP"
            );
        }

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));

        user.setVerified(true);

        userRepository.save(user);

        otpRepository.delete(otp);

        return "OTP verified successfully";
    }
}