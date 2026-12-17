package com.example.hospital.exception;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.AccessDeniedException;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class)
 public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException ex){return error(HttpStatus.NOT_FOUND,ex.getMessage());}
 @ExceptionHandler(BusinessRuleException.class)
 public ResponseEntity<Map<String,Object>> badRule(BusinessRuleException ex){return error(HttpStatus.BAD_REQUEST,ex.getMessage());}
 @ExceptionHandler({MethodArgumentNotValidException.class,ConstraintViolationException.class,IllegalArgumentException.class})
 public ResponseEntity<Map<String,Object>> invalid(Exception ex){return error(HttpStatus.BAD_REQUEST,"Invalid request: "+ex.getMessage());}
 @ExceptionHandler(DataIntegrityViolationException.class)
 public ResponseEntity<Map<String,Object>> conflict(DataIntegrityViolationException ex){return error(HttpStatus.CONFLICT,"The operation conflicts with an existing record");}
 @ExceptionHandler(AccessDeniedException.class)
 public ResponseEntity<Map<String,Object>> denied(AccessDeniedException ex){return error(HttpStatus.FORBIDDEN,"Forbidden");}
 private ResponseEntity<Map<String,Object>> error(HttpStatus status,String message){
  Map<String,Object> body=new LinkedHashMap<>(); body.put("timestamp",java.time.Instant.now().toString()); body.put("status",status.value()); body.put("error",status.getReasonPhrase()); body.put("message",message);
  return ResponseEntity.status(status).body(body);
 }
}
