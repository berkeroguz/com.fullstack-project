package com.berker.ecommerce.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Tüm endpointlere izin ver
                .allowedOrigins("http://localhost:5173", "http://localhost:3000") // React'in çalışacağı portlar
                .allowedMethods("GET", "POST", "PUT", "DELETE") // Hangi metodlara izin var?
                .allowedHeaders("*");
    }
}