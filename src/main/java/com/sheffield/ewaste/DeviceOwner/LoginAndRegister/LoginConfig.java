//package com.sheffield.ewaste.DeviceOwner.LoginAndRegister;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//
//@Configuration
//@EnableWebSecurity
//public class LoginConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
////        http
////                .authorizeHttpRequests(auth ->
////                        auth.anyRequest().authenticated())
////                .oauth2Login(Customizer.withDefaults())
////                .formLogin(Customizer.withDefaults())
////        ;
//
//
//
//
//
//        return http.build();
//    }
//}
//
//
//
////import org.springframework.context.annotation.Bean;
////import org.springframework.context.annotation.Configuration;
////import org.springframework.http.HttpStatus;
////import org.springframework.security.config.annotation.web.builders.HttpSecurity;
////import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
////import org.springframework.security.web.SecurityFilterChain;
////import org.springframework.security.web.authentication.HttpStatusEntryPoint;
////
////// This code enable Google's Gmail based login
////
////@Configuration
////@EnableWebSecurity
////public class LoginConfig {
////
////    @Bean
////    public SecurityFilterChain springSecurityFilterChainMethod(HttpSecurity http) throws Exception {
////        http
////                .csrf(csrf -> csrf.disable())
////                .authorizeHttpRequests(auth -> auth
////                        .requestMatchers("/api/**").authenticated()
////                        .anyRequest().permitAll()
////                )
////                .formLogin(form -> form
//////                        .loginPage("/") // 👈 this is your custom login page endpoint
////                        .permitAll()
////                )
////                .exceptionHandling(ex -> ex
////                        .defaultAuthenticationEntryPointFor(
////                                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED), // 👈 return 401 for APIs
////                                request -> request.getRequestURI().startsWith("/api/")
////                        )
////                )
////                .oauth2Login(oauth2 -> oauth2
////                        .defaultSuccessUrl("https://ewaste.cc/", true)
////                )
////                .logout(logout -> logout.permitAll());
////
////        return http.build();
////    }
////}
