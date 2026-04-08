package com.yhj.scheduler.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC Configuration for the Scheduler Platform.
 * Handles view controllers and static resources.
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * Register simple view controllers that don't require controller logic.
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Redirect root to dashboard
        registry.addRedirectViewController("/", "/dashboard");

        // Simple pages
        registry.addViewController("/dashboard").setViewName("layout/dashboard");
        registry.addViewController("/health").setViewName("health");
        registry.addViewController("/error").setViewName("error");
    }
}