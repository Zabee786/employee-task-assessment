package com.assessment.employee.controller;

import com.assessment.employee.dto.AuthDtos.*; import com.assessment.employee.dto.UserDtos.UserRequest; import com.assessment.employee.entity.*; import com.assessment.employee.exception.ApiException; import com.assessment.employee.repository.UserRepository; import com.assessment.employee.security.JwtService; import com.assessment.employee.service.UserService;
import jakarta.validation.Valid; import org.springframework.security.authentication.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/auth")
public class AuthController {
  private final AuthenticationManager auth; private final JwtService jwt; private final UserRepository users; private final UserService userService;
  public AuthController(AuthenticationManager auth, JwtService jwt, UserRepository users, UserService userService){ this.auth=auth; this.jwt=jwt; this.users=users; this.userService=userService; }
  @PostMapping("/login") public LoginResponse login(@Valid @RequestBody LoginRequest req){ auth.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password())); User u=users.findByEmail(req.email()).orElseThrow(); String token=jwt.generateToken(u.getEmail(), u.getRole().name(), u.getId()); return new LoginResponse(token, u.getRole().name(), u.getEmail(), u.getId(), u.getName()); }
  @PostMapping("/register") public Object register(@Valid @RequestBody RegisterRequest req){ Role role = req.role()==null || req.role().isBlank() ? Role.EMPLOYEE : Role.valueOf(req.role().toUpperCase()); return userService.create(new UserRequest(req.name(), req.email(), req.password(), role)); }
}
