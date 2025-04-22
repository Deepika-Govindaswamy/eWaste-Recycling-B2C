package com.sheffield.ewaste.DeviceOwner.LoginAndRegister;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

// This code enable Google's Gmail based login

@Configuration
@EnableWebSecurity
public class LoginConfig {

    @Bean
    public SecurityFilterChain springSecurityFilterChainMethod(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
//                        .loginPage("/user") // 👈 this is your custom login page endpoint
                        .permitAll()
                )
                .oauth2Login(oauth2 -> oauth2
                        .defaultSuccessUrl("/api/user", true)
                )
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}
