package com.bank.user.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class RegisterRequest {

    @NotBlank
    private String fullName;

    @Past
    private LocalDate dob;

    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String residentialAddress;

    @NotBlank
    private String preferredAccount;

    @NotBlank
    private String idType;

    @NotBlank
    private String idNumber;

    @NotBlank
    private String occupation;

    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
}
