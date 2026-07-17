package com.homestay.reservation.service;

import com.homestay.reservation.dto.AuthDto.*;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    MessageResponse register(RegisterRequest request);
    MessageResponse forgotPassword(ForgotPasswordRequest request);
    MessageResponse resetPassword(ResetPasswordRequest request);
}
