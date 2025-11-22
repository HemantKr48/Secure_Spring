package com.auth.SecureSpring.dto;
import com.auth.SecureSpring.model.Role;
import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class RegisterRequest {
    private String firstName;
    private String lastName;
    private String username; // email
    private String password;
    private Role role;
}