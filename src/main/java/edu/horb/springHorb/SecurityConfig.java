package edu.horb.springHorb;/*
  @author Bogdan
  @project springHorb
  @class SecurityConfig
  @version 1.0.0
  @since 06.10.2025 - 23.00
*/

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;

@Component
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Вимикаємо CSRF для тестів
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
                .httpBasic(customizer -> {}); // 🔹 новий стиль замість deprecated httpBasic()
        return http.build();
    }
}
