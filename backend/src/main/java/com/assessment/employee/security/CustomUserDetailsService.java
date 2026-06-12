package com.assessment.employee.security;
import com.assessment.employee.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
  private final UserRepository users;
  public CustomUserDetailsService(UserRepository users){ this.users = users; }
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    var user = users.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    return org.springframework.security.core.userdetails.User.withUsername(user.getEmail()).password(user.getPassword()).roles(user.getRole().name()).build();
  }
}
