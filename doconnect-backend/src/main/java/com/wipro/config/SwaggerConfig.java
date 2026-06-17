package com.wipro.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

// ✅ ADD THESE IMPORTS
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

                // ✅ BASIC INFO (your existing code)
                .info(new Info()
                        .title("DoConnect API Documentation")
                        .version("1.0")
                        .description("REST API documentation for DoConnect Discussion Platform")
                        .contact(new Contact()
                                .name("Wipro Capstone Project")
                                .email("support@wipro.com")))

                // ✅ ADD THIS (IMPORTANT → shows Authorize button)
                .addSecurityItem(new SecurityRequirement().addList("BearerAuth"))

                // ✅ DEFINE SECURITY SCHEME (JWT)
                .components(new Components()
                        .addSecuritySchemes("BearerAuth",
                                new SecurityScheme()
                                        .name("Authorization")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}
