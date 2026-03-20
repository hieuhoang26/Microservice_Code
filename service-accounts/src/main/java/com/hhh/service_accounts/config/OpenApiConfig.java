package com.hhh.service_accounts.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI serviceAccountsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Service Accounts API")
                        .description("API documentation for Service Accounts microservice")
                        .version("v0.0.1"));
    }
}
