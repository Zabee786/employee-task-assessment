package com.assessment.employee.dto;
import jakarta.validation.constraints.*;

public class AuthDtos {
  public record LoginRequest(@NotBlank @Email String email, @NotBlank String password) {}
  public record RegisterRequest(@NotBlank String name, @NotBlank @Email String email, @NotBlank @Size(min=6) String password, String role) {}
  public record LoginResponse(String token, String role, String username, Long userId, String name) {}
}
