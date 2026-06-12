package com.assessment.employee.controller;
import com.assessment.employee.dto.UserDtos.UserResponse; import com.assessment.employee.repository.UserRepository; import com.assessment.employee.service.UserService; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api")
public class ProfileController {
  private final UserRepository users; private final UserService userService;
  public ProfileController(UserRepository users, UserService userService){ this.users=users; this.userService=userService; }
  @GetMapping("/me") public UserResponse me(Authentication auth){ return userService.toDto(users.findByEmail(auth.getName()).orElseThrow()); }
}
