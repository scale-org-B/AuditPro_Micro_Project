package com.example.auditdashboard.config;
 
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;
 
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Lightweight Audit Dashboard API",
                version = "1.0",
                description = "Role-based audit and issue management backend"
        )
)
public class OpenApiConfig {
}