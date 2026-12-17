package com.example.hospital.controller;
import com.example.hospital.dto.*; import com.example.hospital.dto.Requests.LoginRequest;
import com.example.hospital.model.UserAccount; import com.example.hospital.repository.UserAccountRepository;
import jakarta.servlet.http.*;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException; import org.springframework.security.core.*; import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthenticationManager auth; private final UserAccountRepository users;
 public AuthController(AuthenticationManager auth,UserAccountRepository users){this.auth=auth;this.users=users;}
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody LoginRequest r,HttpServletRequest request){
  try{Authentication a=auth.authenticate(new UsernamePasswordAuthenticationToken(r.username(),r.password()));SecurityContextHolder.getContext().setAuthentication(a);request.getSession(true).setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,SecurityContextHolder.getContext());UserAccount u=users.findByUsernameIgnoreCase(r.username()).orElseThrow();return ResponseEntity.ok(new LoginResponse(u.getUsername(),u.getRole(),u.getPatient()!=null?u.getPatient().getPatientId():null,u.getDoctor()!=null?u.getDoctor().getDoctorId():null));}
  catch(AuthenticationException ex){return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(java.util.Map.of("message","Invalid username or password")); }
 }
 @PostMapping("/logout") public ResponseEntity<Void> logout(HttpServletRequest q,HttpServletResponse r){q.getSession(false);if(q.getSession(false)!=null)q.getSession(false).invalidate();SecurityContextHolder.clearContext();return ResponseEntity.noContent().build();}
 @GetMapping("/me") public ResponseEntity<?> me(Authentication authentication){if(authentication==null||!authentication.isAuthenticated())return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();UserAccount u=users.findByUsernameIgnoreCase(authentication.getName()).orElseThrow();return ResponseEntity.ok(new LoginResponse(u.getUsername(),u.getRole(),u.getPatient()!=null?u.getPatient().getPatientId():null,u.getDoctor()!=null?u.getDoctor().getDoctorId():null));}
}
