package com.j2ee.carbooking.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ForgotPasswordRequest {
    @NotBlank 
    @Email
    private String email;

    // Explicit getters/setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

