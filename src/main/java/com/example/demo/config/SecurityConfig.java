package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Security setup is intentionally minimal for now.
 * <p>
 * JWT tokens are issued on login ({@code JwtUtil}), and passwords are hashed with BCrypt,
 * but there is no JWT authentication filter on the request chain yet — endpoints under
 * {@code /auth}, {@code /admin}, and {@code /user} are currently permitAll.
 * Full JWT enforcement / RBAC can be added later without changing the controller layout.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/admin/**").permitAll()
                        .requestMatchers("/user/**").permitAll()
                        .anyRequest().permitAll()
                );
        return http.build();
    }
}
