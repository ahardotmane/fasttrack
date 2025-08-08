package com.fasttrack.config;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.parameters.HeaderParameter;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @io.swagger.v3.oas.annotations.info.Info(
                title = "Fast Track Backend",
                version = "v1",
                description = "API documentation for Fast Track"
        ),
        security = @io.swagger.v3.oas.annotations.security.SecurityRequirement(name = "bearerAuth")
)
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components().addSecuritySchemes("bearerAuth",
                        new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                ))
                .info(new Info()
                        .title("Fast Track Backend")
                        .version("v1")
                        .description("Comprehensive backend APIs for managing bookings, tickets, users, and more.")
                );
    }

    @Bean
    public OpenApiCustomizer globalHeaderCustomizer() {
        return openApi -> {
            Parameter acceptLanguageHeader = new HeaderParameter()
                    .name("Accept-Language")
                    .description("Preferred language (e.g., en, fr)")
                    .required(false)
                    .example("en");

            openApi.getPaths().forEach((path, pathItem) -> {
                for (PathItem.HttpMethod method : pathItem.readOperationsMap().keySet()) {
                    Operation operation = pathItem.readOperationsMap().get(method);
                    operation.addParametersItem(acceptLanguageHeader);
                }
            });
        };
    }
}