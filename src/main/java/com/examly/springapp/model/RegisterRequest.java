package com.examly.springapp.model;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

// Plain request class for JSON binding on registration.
// No separate DTO package was used since neither the SRS nor the Problem
// Statement calls for one — see the notes at the end of this response.
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be 3-50 characters")
    private String username;

    @NotBlank(message = "Please enter a valid email address")
    @Email(message = "Please enter a valid email address")
    private String email;

    @NotBlank(message = "Password must meet security requirements")
    @Size(min = 8, message = "Password must meet security requirements")
    private String password;

    @NotNull(message = "Valid date of birth is required")
    private LocalDate dateOfBirth;

    private User.FitnessLevel fitnessLevel;

    private User.Role role = User.Role.STANDARD_USER;

    public RegisterRequest() {}

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public User.FitnessLevel getFitnessLevel() { return fitnessLevel; }
    public void setFitnessLevel(User.FitnessLevel fitnessLevel) { this.fitnessLevel = fitnessLevel; }

    public User.Role getRole() { return role; }
    public void setRole(User.Role role) { this.role = role; }
}
