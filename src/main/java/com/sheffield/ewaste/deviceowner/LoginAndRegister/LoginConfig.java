package com.sheffield.ewaste.deviceowner.LoginAndRegister;

//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Slf4j
//@Configuration
//@EnableWebSecurity
//@RequiredArgsConstructor
//public class LoginConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//                .csrf(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(auth ->
//                        auth.anyRequest().authenticated())
//                .oauth2Login(oauth -> oauth
//                        .defaultSuccessUrl("/hello", true)
//                )
//                .logout(logout -> logout.logoutSuccessUrl("https://www.google.com/"))
//        ;
//
//        log.info(http.toString());
//
//        return http.build();
//    }
//}
import com.sheffield.ewaste.config.CorsConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfigurationSource;

/*@Slf4j
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor*/
public class LoginConfig {

    // 如果你选择用自动注入 Cors 配置类，也可以把这一行替换成 @Autowired
   /* private final CorsConfigurationSource corsConfigurationSource = new CorsConfig().corsConfigurationSource();

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors
                        .configurationSource(corsConfigurationSource)
                )
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated()
                )
                .oauth2Login(oauth -> oauth
                        .defaultSuccessUrl("/hello", true)
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("https://www.google.com/")
                );

        log.info("SecurityFilterChain initialized successfully");

        return http.build();
    }*/
}
