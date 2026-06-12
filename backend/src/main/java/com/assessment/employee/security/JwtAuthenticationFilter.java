package com.assessment.employee.security;

import jakarta.servlet.*; import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
  private final JwtService jwtService; private final CustomUserDetailsService userDetailsService;
  public JwtAuthenticationFilter(JwtService jwtService, CustomUserDetailsService uds){ this.jwtService=jwtService; this.userDetailsService=uds; }
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
    String header = request.getHeader("Authorization");
    if(header != null && header.startsWith("Bearer ")){
      String token = header.substring(7);
      if(jwtService.isValid(token) && SecurityContextHolder.getContext().getAuthentication()==null){
        String email = jwtService.extractEmail(token);
        UserDetails details = userDetailsService.loadUserByUsername(email);
        var auth = new UsernamePasswordAuthenticationToken(details, null, details.getAuthorities());
        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(auth);
      }
    }
    chain.doFilter(request, response);
  }
}
