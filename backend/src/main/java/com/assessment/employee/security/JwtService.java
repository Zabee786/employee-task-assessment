package com.assessment.employee.security;

import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets; import java.security.Key; import java.util.*;

@Service
public class JwtService {
  @Value("${app.jwt.secret}") private String secret;
  @Value("${app.jwt.expiration-ms}") private long expirationMs;
  private Key key(){ return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); }
  public String generateToken(String email, String role, Long userId){
    return Jwts.builder().subject(email).claim("role", role).claim("userId", userId).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+expirationMs)).signWith(key()).compact();
  }
  public String extractEmail(String token){ return claims(token).getSubject(); }
  public boolean isValid(String token){ try { claims(token); return true; } catch (JwtException | IllegalArgumentException e){ return false; } }
  private Claims claims(String token){ return Jwts.parser().verifyWith((javax.crypto.SecretKey) key()).build().parseSignedClaims(token).getPayload(); }
}
