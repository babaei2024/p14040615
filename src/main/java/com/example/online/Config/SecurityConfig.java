package com.example.online.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()) // خاموش کردن CSRF
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // همه درخواست‌ها آزاد
                )
                .headers(headers -> headers.frameOptions(frame -> frame.disable())); // برای H2 Console
        return http.build();
    }
}