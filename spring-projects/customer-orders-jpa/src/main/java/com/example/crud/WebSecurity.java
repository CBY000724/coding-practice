package com.example.crud;


import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class WebSecurity {
    @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // 과제용 로그인 없는 앱. 변경 요청에는 기본 CSRF 보호를 유지한다.
        return http.authorizeHttpRequests(a -> a.anyRequest().permitAll()).build();
    }
}
