package com.example.AuthX.service;

import com.example.AuthX.dto.ForgotPasswordRequest;
import com.example.AuthX.dto.MessageResponse;
import com.example.AuthX.dto.ResetPasswordRequest;
import com.example.AuthX.entity.PasswordResetToken;
import com.example.AuthX.entity.User;
import com.example.AuthX.repository.PasswordResetTokenRepository;
import com.example.AuthX.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PasswordResetService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static final int EXPIRATION_MINUTES = 30;

    public MessageResponse forgotPassword(ForgotPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("No account found with that email"));

        // Remove any existing token for this user
        tokenRepository.deleteByUser_Id(user.getId());

        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = PasswordResetToken.builder()
                .token(token)
                .user(user)
                .expiryDate(LocalDateTime.now().plusMinutes(EXPIRATION_MINUTES))
                .build();

        tokenRepository.save(resetToken);

        // TODO: send this token via email using JavaMailSender
        // For now it's returned in the response so you can test it in Postman
        return new MessageResponse("Password reset token generated: " + token);
    }

    public MessageResponse resetPassword(ResetPasswordRequest request) {
        PasswordResetToken resetToken = tokenRepository.findByToken(request.getToken())
                .orElseThrow(() -> new RuntimeException("Invalid reset token"));

        if (resetToken.isExpired()) {
            throw new RuntimeException("Reset token has expired");
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        tokenRepository.delete(resetToken);

        return new MessageResponse("Password has been reset successfully!");
    }
}