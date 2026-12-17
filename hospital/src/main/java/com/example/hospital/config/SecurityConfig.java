package com.example.hospital.config;
import com.example.hospital.model.UserAccount;
import com.example.hospital.repository.UserAccountRepository;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.*;
import java.util.List;
@Configuration @EnableMethodSecurity
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService userDetailsService(UserAccountRepository repo){return username->repo.findByUsernameIgnoreCase(username).filter(u->Boolean.TRUE.equals(u.getEnabled())).map(u->User.withUsername(u.getUsername()).password(u.getPasswordHash()).authorities(new SimpleGrantedAuthority("ROLE_"+u.getRole().name())).build()).orElseThrow(()->new UsernameNotFoundException("Unknown or disabled account")); }
 @Bean AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)throws Exception{return configuration.getAuthenticationManager();}
 @Bean SecurityFilterChain security(HttpSecurity http)throws Exception{
  http.csrf(c->c.disable()).cors(c->c.configurationSource(cors())).authorizeHttpRequests(a->a.requestMatchers("/","/index.html","/login.html","/assets/**","/*.html","/api/auth/login","/api/auth/logout","/api/auth/me","/error").permitAll().requestMatchers("/api/**").authenticated().anyRequest().permitAll());
  http.exceptionHandling(e->e.authenticationEntryPoint((q,r,x)->r.sendError(HttpStatus.UNAUTHORIZED.value(),"Unauthorized")).accessDeniedHandler((q,r,x)->r.sendError(HttpStatus.FORBIDDEN.value(),"Forbidden")));
  http.sessionManagement(s->s.maximumSessions(5));
  return http.build();
 }
 private CorsConfigurationSource cors(){CorsConfiguration c=new CorsConfiguration();c.setAllowedOrigins(List.of("http://localhost:8081"));c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));c.setAllowedHeaders(List.of("*"));c.setAllowCredentials(true);UrlBasedCorsConfigurationSource s=new UrlBasedCorsConfigurationSource();s.registerCorsConfiguration("/**",c);return s;}
}
