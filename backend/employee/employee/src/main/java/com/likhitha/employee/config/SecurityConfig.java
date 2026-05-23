package com.likhitha.employee.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disable CSRF for simple REST and AJAX calls
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/employees", "/employees/**", "/api/**", "/css/**", "/js/**").permitAll()
                        .anyRequest().permitAll() // Allow everything to ensure no blocking
                );

        return http.build();
    }
}