package com.assessment.employee.controller;

import com.assessment.employee.dto.UserDtos.*; import com.assessment.employee.service.UserService; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import java.util.List;

@RestController @RequestMapping("/api/employees")
public class EmployeeController {
  private final UserService service; public EmployeeController(UserService service){ this.service=service; }
  @PostMapping public UserResponse create(@Valid @RequestBody UserRequest req){ return service.create(req); }
  @GetMapping public List<UserResponse> all(){ return service.all(); }
  @GetMapping("/only") public List<UserResponse> employeesOnly(){ return service.employees(); }
  @GetMapping("/{id}") public UserResponse get(@PathVariable Long id){ return service.get(id); }
  @PutMapping("/{id}") public UserResponse update(@PathVariable Long id, @Valid @RequestBody UserRequest req){ return service.update(id, req); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ service.delete(id); }
}
