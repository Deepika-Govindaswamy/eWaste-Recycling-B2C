package com.sheffield.ewaste.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
        // Let Spring Security use the cross-domain rules of CorsConfig above
                .cors(Customizer.withDefaults())
        // Turn off CSRF (if you are based on token instead of session)
                .csrf(csrf -> csrf.disable())
        // Release login and password change interfaces, other interfaces require authentication
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/login", "/api/change-password").permitAll()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}

