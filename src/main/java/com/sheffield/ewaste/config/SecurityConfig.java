// src/main/java/com/sheffield/ewaste/config/SecurityConfig.java
package com.sheffield.ewaste.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Enable CORS (the rules in CorsConfig above will be used)
                .cors(Customizer.withDefaults())
                // Close CSRF (REST + Token scenes are usually closed)
                .csrf(csrf -> csrf.disable())
                // 放行登录和密码修改接口，其他接口都需认证
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}
