package com.homestay.reservation.service.impl;

import com.homestay.reservation.dto.AuthDto.*;
import com.homestay.reservation.entity.Role;
import com.homestay.reservation.entity.User;
import com.homestay.reservation.exception.BadRequestException;
import com.homestay.reservation.exception.ResourceNotFoundException;
import com.homestay.reservation.repository.RoleRepository;
import com.homestay.reservation.repository.UserRepository;
import com.homestay.reservation.security.JwtUtils;
import com.homestay.reservation.security.UserDetailsImpl;
import com.homestay.reservation.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    // Temporary storage for forgot password tokens
    private final Map<String, String> resetTokens = new HashMap<>();

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        
        // Find role and permissions
        String role = "";
        List<String> permissions = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        if (!permissions.isEmpty()) {
            // Find role name (starts with ROLE_)
            role = permissions.stream()
                    .filter(auth -> auth.startsWith("ROLE_"))
                    .findFirst()
                    .orElse("");
        }

        return AuthResponse.builder()
                .token(jwt)
                .id(userDetails.getId())
                .username(userDetails.getUsername())
                .email(userDetails.getEmail())
                .role(role)
                .permissions(permissions)
                .build();
    }

    @Override
    @Transactional
    public MessageResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Error: Username is already taken!");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Error: Email is already in use!");
        }

        // Determine Role
        String roleStr = request.getRole();
        if (roleStr == null || roleStr.isEmpty()) {
            roleStr = "ROLE_CUSTOMER";
        } else if (!roleStr.startsWith("ROLE_")) {
            roleStr = "ROLE_" + roleStr.toUpperCase();
        }

        Role role = roleRepository.findByName(roleStr)
                .orElseThrow(() -> new ResourceNotFoundException("Error: Role " + request.getRole() + " not found."));

        // Create new user's account
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .phone(request.getPhone())
                .role(role)
                .status("ACTIVE")
                .build();

        userRepository.save(user);

        return new MessageResponse("User registered successfully!");
    }

    @Override
    public MessageResponse forgotPassword(ForgotPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + request.getEmail()));

        // Generate token and link to user email
        String token = UUID.randomUUID().toString().substring(0, 6).toUpperCase(); // 6 character code
        resetTokens.put(user.getEmail(), token);

        // In a real application, we would send this via email.
        System.out.println("====== PASSWORD RESET CODE ======");
        System.out.println("User: " + user.getUsername());
        System.out.println("Code: " + token);
        System.out.println("=================================");

        return new MessageResponse("Password reset code sent to email (simulated code: " + token + ")");
    }

    @Override
    @Transactional
    public MessageResponse resetPassword(ResetPasswordRequest request) {
        String storedToken = resetTokens.get(request.getEmail());
        if (storedToken == null || !storedToken.equals(request.getToken())) {
            throw new BadRequestException("Invalid reset token or email!");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + request.getEmail()));

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        // Remove token after use
        resetTokens.remove(request.getEmail());

        return new MessageResponse("Password reset successfully!");
    }
}
