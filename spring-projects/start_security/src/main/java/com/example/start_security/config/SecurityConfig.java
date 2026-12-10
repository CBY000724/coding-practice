package com.example.start_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 모든 요청에 대해 로그인을 요구하지 않고 허용
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                // 필요에 따라 CSRF 보호 비활성화 (API 서버 등의 경우)
                .csrf(csrf -> csrf.disable());

        return http.build();
    }
}

