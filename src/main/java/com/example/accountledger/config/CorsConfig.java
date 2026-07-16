package com.example.accountledger.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    // 允許的前端來源，可用逗號分隔多個網域，由環境變數 APP_CORS_ALLOWED_ORIGINS 覆寫
    @Value("${app.cors.allowed-origins}")
    private String[] allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins(allowedOrigins) //vue
            .allowedMethods("GET", "POST", "PUT")
            .allowedHeaders("*");
    }
}
