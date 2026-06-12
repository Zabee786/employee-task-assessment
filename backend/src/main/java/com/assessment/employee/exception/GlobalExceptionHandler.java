package com.assessment.employee.exception;

import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
  record ErrorResponse(LocalDateTime timestamp, int status, String error, String message) {}
  @ExceptionHandler(ResourceNotFoundException.class)
  ResponseEntity<ErrorResponse> notFound(ResourceNotFoundException ex){ return body(HttpStatus.NOT_FOUND, ex.getMessage()); }
  @ExceptionHandler({ApiException.class, IllegalArgumentException.class})
  ResponseEntity<ErrorResponse> bad(RuntimeException ex){ return body(HttpStatus.BAD_REQUEST, ex.getMessage()); }
  @ExceptionHandler(AccessDeniedException.class)
  ResponseEntity<ErrorResponse> denied(AccessDeniedException ex){ return body(HttpStatus.FORBIDDEN, "Access denied"); }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex){
    Map<String,String> fields = new HashMap<>();
    ex.getBindingResult().getFieldErrors().forEach(e -> fields.put(e.getField(), e.getDefaultMessage()));
    return ResponseEntity.badRequest().body(Map.of("timestamp", LocalDateTime.now(), "status", 400, "error", "Validation failed", "fields", fields));
  }
  private ResponseEntity<ErrorResponse> body(HttpStatus status, String message){ return ResponseEntity.status(status).body(new ErrorResponse(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message)); }
}
