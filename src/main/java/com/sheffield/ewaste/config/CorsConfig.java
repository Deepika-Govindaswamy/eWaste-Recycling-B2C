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
     * 注册一个全局的 CorsFilter，优先级最高，放行所有域、所有方法、所有头，
     * 支持携带 Cookie 和 Authorization 头，预检缓存 1 年。
     */
    @Bean
    @Order(Ordered.HIGHEST_PRECEDENCE)
    public FilterRegistrationBean<CorsFilter> corsFilterRegistration() {
        CorsConfiguration config = new CorsConfiguration();
        // 允许任意域名
        config.setAllowedOriginPatterns(List.of("*"));
        // 允许任意 HTTP 方法
        config.setAllowedMethods(List.of("*"));
        // 允许任意请求头
        config.setAllowedHeaders(List.of("*"));
        // 允许携带 Cookie/Authorization header
        config.setAllowCredentials(true);
        // 预检请求有效期 1 年
        config.setMaxAge(31_536_000L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有路径应用此配置
        source.registerCorsConfiguration("/**", config);

        CorsFilter corsFilter = new CorsFilter(source);
        FilterRegistrationBean<CorsFilter> bean = new FilterRegistrationBean<>(corsFilter);
        bean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return bean;
    }
}
