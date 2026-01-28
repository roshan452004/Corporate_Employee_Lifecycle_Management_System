package com.example.EmployeeLifecyclemanagementSystem.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public GroupedOpenApi employeeApis() {
        return GroupedOpenApi.builder()
                .group("employees-api")
                .pathsToMatch("/api/**")
                .build();
    }
}
