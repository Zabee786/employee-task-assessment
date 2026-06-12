package com.assessment.employee.controller;

import com.assessment.employee.dto.TaskDtos.*; import com.assessment.employee.repository.UserRepository; import com.assessment.employee.service.TaskService; import jakarta.validation.Valid; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.List;

@RestController @RequestMapping("/api/tasks")
public class TaskController {
  private final TaskService service; private final UserRepository users;
  public TaskController(TaskService service, UserRepository users){ this.service=service; this.users=users; }
  @PostMapping public TaskResponse create(@Valid @RequestBody TaskRequest req){ return service.create(req); }
  @GetMapping public List<TaskResponse> all(){ return service.all(); }
  @GetMapping("/{id}") public TaskResponse get(@PathVariable Long id){ return service.get(id); }
  @PutMapping("/{id}") public TaskResponse update(@PathVariable Long id, @Valid @RequestBody TaskRequest req){ return service.update(id, req); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ service.delete(id); }
  @GetMapping("/my-tasks") public List<TaskResponse> myTasks(Authentication auth){ return service.myTasks(currentUserId(auth)); }
  @PutMapping("/{id}/status") public TaskResponse status(@PathVariable Long id, @Valid @RequestBody StatusRequest req, Authentication auth){ return service.updateOwnStatus(id, currentUserId(auth), req); }
  private Long currentUserId(Authentication auth){ return users.findByEmail(auth.getName()).orElseThrow().getId(); }
}
