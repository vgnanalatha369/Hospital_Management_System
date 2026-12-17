package com.example.hospital.config;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.*;
import java.util.List;
@Configuration
@SuppressWarnings("deprecation")
public class SecurityConfig {
 @Bean UserDetailsService users(){
  return new InMemoryUserDetailsManager(
   User.withUsername("admin").password("admin123").roles("ADMIN").build(),
   User.withUsername("receptionist").password("reception123").roles("RECEPTIONIST").build(),
   User.withUsername("doctor").password("doctor123").roles("DOCTOR").build(),
   User.withUsername("patient").password("patient123").roles("PATIENT").build());
 }
 @Bean PasswordEncoder passwordEncoder(){return NoOpPasswordEncoder.getInstance();}
 @Bean SecurityFilterChain security(HttpSecurity http)throws Exception{
  http.csrf(c->c.disable()).cors(Customizer.withDefaults()).authorizeHttpRequests(a->a
   .requestMatchers(HttpMethod.OPTIONS,"/**").permitAll()
   .requestMatchers("/api/departments/**","/api/doctors/**").hasAnyRole("ADMIN","RECEPTIONIST","DOCTOR","PATIENT")
   .requestMatchers("/api/patients/**").hasAnyRole("ADMIN","RECEPTIONIST","PATIENT")
   .requestMatchers("/api/appointments/**").hasAnyRole("ADMIN","RECEPTIONIST","DOCTOR","PATIENT")
   .requestMatchers("/api/medical-records/**").hasAnyRole("ADMIN","DOCTOR","PATIENT")
   .requestMatchers("/api/payments/**").hasAnyRole("ADMIN","RECEPTIONIST","PATIENT")
   .anyRequest().authenticated()).httpBasic(Customizer.withDefaults());
  return http.build();
 }
 @Bean CorsConfigurationSource cors(){
  CorsConfiguration c=new CorsConfiguration();c.setAllowedOriginPatterns(List.of("*"));
  c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));c.setAllowedHeaders(List.of("*"));
  UrlBasedCorsConfigurationSource s=new UrlBasedCorsConfigurationSource();s.registerCorsConfiguration("/**",c);return s;
 }
}
