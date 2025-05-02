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

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .cors(cors -> cors.disable()) // 可启用也可禁用，按需
//                .csrf(csrf -> csrf.disable()) // 新写法，替代 .csrf().disable()
//                .authorizeHttpRequests(auth -> auth
//                        .anyRequest().permitAll()
//                );
//
//        return http.build();
//    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 让 Spring Security 使用上面 CorsConfig 的跨域规则
                .cors(Customizer.withDefaults())
                // 关闭 CSRF（如果你基于 token 而非 session）
                .csrf(csrf -> csrf.disable())
                // 放行登录和改密接口，其他接口都需要认证
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/login", "/api/change-password").permitAll()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}

