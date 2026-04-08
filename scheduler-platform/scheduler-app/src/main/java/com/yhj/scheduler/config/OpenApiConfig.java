package com.yhj.scheduler.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI/Swagger configuration for API documentation.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI schedulerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cloud Scheduler Platform API")
                        .description("Enterprise-grade scheduling and resource management system API documentation")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Scheduler Platform Team")
                                .email("scheduler-support@yhj.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("/")
                                .description("Development Server"),
                        new Server()
                                .url("https://scheduler.yhj.com")
                                .description("Production Server")));
    }
}