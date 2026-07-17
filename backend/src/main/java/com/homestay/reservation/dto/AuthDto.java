package com.homestay.reservation.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class AuthDto {

    public static class LoginRequest {

        @NotBlank(message = "Username is required")
        private String username;

        @NotBlank(message = "Password is required")
        private String password;
        public LoginRequest() {}

        public LoginRequest(String username, String password) {
            this.username = username;
            this.password = password;
        }

        public String getUsername() {
            return this.username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return this.password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

    }

    public static class RegisterRequest {

        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
        private String username;

        @NotBlank(message = "Password is required")
        @Size(min = 6, max = 100, message = "Password must be at least 6 characters")
        private String password;

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;

        private String phone;

        @NotBlank(message = "Role is required")
        private String role; // e.g. ROLE_CUSTOMER, ROLE_RECEPTIONIST
        public RegisterRequest() {}

        public RegisterRequest(String username, String password, String email, String phone, String role) {
            this.username = username;
            this.password = password;
            this.email = email;
            this.phone = phone;
            this.role = role;
        }

        public String getUsername() {
            return this.username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return this.password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhone() {
            return this.phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getRole() {
            return this.role;
        }

        public void setRole(String role) {
            this.role = role;
        }

    }

    public static class AuthResponse {

        private String token;
        private String type = "Bearer";
        private Long id;
        private String username;
        private String email;
        private String role;
        private List<String> permissions;
        public AuthResponse() {}

        public AuthResponse(String token, String type, Long id, String username, String email, String role, List<String> permissions) {
            this.token = token;
            this.type = type;
            this.id = id;
            this.username = username;
            this.email = email;
            this.role = role;
            this.permissions = permissions;
        }

        public String getToken() {
            return this.token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getType() {
            return this.type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Long getId() {
            return this.id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getUsername() {
            return this.username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getRole() {
            return this.role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public List<String> getPermissions() {
            return this.permissions;
        }

        public void setPermissions(List<String> permissions) {
            this.permissions = permissions;
        }

        public static AuthResponseBuilder builder() {
            return new AuthResponseBuilder();
        }

        public static class AuthResponseBuilder {
            private String token;
            private String type;
            private Long id;
            private String username;
            private String email;
            private String role;
            private List<String> permissions;

            public AuthResponseBuilder token(String token) {
                this.token = token;
                return this;
            }

            public AuthResponseBuilder type(String type) {
                this.type = type;
                return this;
            }

            public AuthResponseBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public AuthResponseBuilder username(String username) {
                this.username = username;
                return this;
            }

            public AuthResponseBuilder email(String email) {
                this.email = email;
                return this;
            }

            public AuthResponseBuilder role(String role) {
                this.role = role;
                return this;
            }

            public AuthResponseBuilder permissions(List<String> permissions) {
                this.permissions = permissions;
                return this;
            }

            public AuthResponse build() {
                return new AuthResponse(this.token, this.type, this.id, this.username, this.email, this.role, this.permissions);
                }
        }

    }

    public static class ForgotPasswordRequest {

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;
        public ForgotPasswordRequest() {}

        public ForgotPasswordRequest(String email) {
            this.email = email;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

    }

    public static class ResetPasswordRequest {

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;

        @NotBlank(message = "New password is required")
        @Size(min = 6, max = 100, message = "Password must be at least 6 characters")
        private String newPassword;

        @NotBlank(message = "Token is required")
        private String token; // Reset code
        public ResetPasswordRequest() {}

        public ResetPasswordRequest(String email, String newPassword, String token) {
            this.email = email;
            this.newPassword = newPassword;
            this.token = token;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getNewPassword() {
            return this.newPassword;
        }

        public void setNewPassword(String newPassword) {
            this.newPassword = newPassword;
        }

        public String getToken() {
            return this.token;
        }

        public void setToken(String token) {
            this.token = token;
        }

    }
    
    public static class MessageResponse {

        private String message;
        public MessageResponse() {}

        public MessageResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return this.message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

    }
}
