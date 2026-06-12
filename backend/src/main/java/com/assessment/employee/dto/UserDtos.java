package com.assessment.employee.dto;
import com.assessment.employee.entity.Role;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class UserDtos {
  public record UserRequest(@NotBlank String name, @NotBlank @Email String email, @Size(min=6) String password, Role role) {}
  public record UserResponse(Long id, String name, String email, Role role, LocalDateTime createdAt, LocalDateTime updatedAt) {}
}
