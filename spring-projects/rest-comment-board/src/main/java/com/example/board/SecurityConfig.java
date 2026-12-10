package com.example.board;


import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
  // 로컬 과제용: 로그인 없이 사용하되 CSRF 보호는 유지한다.
  return http.authorizeHttpRequests(a->a.anyRequest().permitAll()).build();
 }
}
