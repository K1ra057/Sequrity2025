package edu.hridasov.sequrity25.config;

/**
 * @author Dmytro
 * @version 1.0.0
 * @project sequrity25
 * @class SecurityConfig
 * @since 09.11.2025 - 22:45
 */

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Вимикаємо CSRF
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated() // всі запити потребують авторизації
                )
                .httpBasic(); // залишаємо Basic Auth

        return http.build();
    }
}
