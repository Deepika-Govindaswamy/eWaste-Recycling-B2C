// src/main/java/com/sheffield/ewaste/config/CorsConfig.java
package com.sheffield.ewaste.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;

import java.util.List;

@Configuration
public class CorsConfig {

    /**
     * Register a global CorsFilter with the highest priority, allowing all domains, all methods, and all headers.
     * Supports carrying Cookies and Authorization headers, and pre-checks and caches for 1 year.
     */

    @Bean
    @Order(Ordered.HIGHEST_PRECEDENCE)
    public FilterRegistrationBean<CorsFilter> corsFilterRegistration() {
        CorsConfiguration config = new CorsConfiguration();
        // Allow any domain name
        config.setAllowedOriginPatterns(List.of("*"));
        // Allow any HTTP method
        config.setAllowedMethods(List.of("*"));
        // Allow any request header
        config.setAllowedHeaders(List.of("*"));
        // Allow Cookie/Authorization header
        config.setAllowCredentials(true);
        // Pre-check request validity period 1 year
        config.setMaxAge(31_536_000L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // Apply this configuration to all paths
        source.registerCorsConfiguration("/**", config);

        CorsFilter corsFilter = new CorsFilter(source);
        FilterRegistrationBean<CorsFilter> bean = new FilterRegistrationBean<>(corsFilter);
        bean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return bean;
    }
}
