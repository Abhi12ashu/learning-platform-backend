package com.learnhub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@SpringBootApplication
@ComponentScan(basePackages = {"com.learnhub", "com.learnhub.controller", "com.learnhub.debug"})
public class LearningPlatformApplication {

    public static void main(String[] args) {
        System.out.println("🚀 STARTING SPRING BOOT APPLICATION...");
        SpringApplication.run(LearningPlatformApplication.class, args);
    }

    @Bean
    public CorsFilter corsFilter() {
        System.out.println("🔄 CORS Filter initialized...");
        
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        
        // ALLOW BOTH LOCALHOST AND NETLIFY DOMAINS
        config.addAllowedOrigin("http://localhost:3000");
        config.addAllowedOrigin("https://cool-twilight-1fe480.netlify.app");
        
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        
        return new CorsFilter(source);
    }
}