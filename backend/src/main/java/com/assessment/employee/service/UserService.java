package com.assessment.employee.service;

import com.assessment.employee.dto.UserDtos.*; import com.assessment.employee.entity.*; import com.assessment.employee.exception.*; import com.assessment.employee.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
  private final UserRepository users; private final PasswordEncoder encoder;
  public UserService(UserRepository users, PasswordEncoder encoder){ this.users=users; this.encoder=encoder; }
  public UserResponse create(UserRequest req){ if(users.existsByEmail(req.email())) throw new ApiException("Email already exists"); User u=new User(); apply(u,req,true); return toDto(users.save(u)); }
  public List<UserResponse> all(){ return users.findAll().stream().map(this::toDto).toList(); }
  public List<UserResponse> employees(){ return users.findByRole(Role.EMPLOYEE).stream().map(this::toDto).toList(); }
  public UserResponse get(Long id){ return toDto(find(id)); }
  public UserResponse update(Long id, UserRequest req){ User u=find(id); if(!u.getEmail().equals(req.email()) && users.existsByEmail(req.email())) throw new ApiException("Email already exists"); apply(u,req,false); return toDto(users.save(u)); }
  public void delete(Long id){ users.delete(find(id)); }
  public User find(Long id){ return users.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found")); }
  private void apply(User u, UserRequest req, boolean create){ u.setName(req.name()); u.setEmail(req.email()); u.setRole(req.role()==null?Role.EMPLOYEE:req.role()); if(create || (req.password()!=null && !req.password().isBlank())) u.setPassword(encoder.encode(req.password())); }
  public UserResponse toDto(User u){ return new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getRole(), u.getCreatedAt(), u.getUpdatedAt()); }
}
