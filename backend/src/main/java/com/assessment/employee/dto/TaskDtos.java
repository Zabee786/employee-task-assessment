package com.assessment.employee.dto;
import com.assessment.employee.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public class TaskDtos {
  public record TaskRequest(@NotBlank String title, String description, TaskStatus status, Priority priority, LocalDate dueDate, @NotNull Long assignedUserId) {}
  public record StatusRequest(@NotNull TaskStatus status) {}
  public record TaskResponse(Long id, String title, String description, TaskStatus status, Priority priority, LocalDate dueDate, Long assignedUserId, String assignedUserName, String assignedUserEmail, LocalDateTime createdAt, LocalDateTime updatedAt) {}
}
