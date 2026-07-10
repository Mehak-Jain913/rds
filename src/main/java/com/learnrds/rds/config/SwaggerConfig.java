package com.learnrds.rds.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title("Learn RDS")
                        .description("Learn RDS which is an AWS service")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Mehak Jain")
                                .email("mehak@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0"))
                )

                .addServersItem(new Server()
                        .url("http://localhost:8080")
                        .description("Local Server"))

                .addServersItem(new Server()
                        .url("https://api.learnrds.com")
                        .description("Production Server"))

                .addSecurityItem(new SecurityRequirement()
                        .addList("BearerAuth"))

                .components(new Components()
                        .addSecuritySchemes("BearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")))

                .externalDocs(new ExternalDocumentation()
                        .description("AWS RDS Documentation")
                        .url("https://docs.aws.amazon.com/AmazonRDS/"));
    }
}