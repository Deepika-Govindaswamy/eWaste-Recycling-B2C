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

    /**
     * Spring Security configuration: enable CORS, disable CSRF, and allow all requests.
     */

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults())   // 使用上面 CorsFilter 的规则
                .csrf(csrf -> csrf.disable())      // 关闭 CSRF
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()      // 放行所有请求
                );
        return http.build();
    }
}
