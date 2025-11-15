package com.spring.challenge.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI baseOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("Challenge API - Tekton Labs")
                        .version("1.0.0")
                        .description("API para cálculo con porcentaje dinámico, caché y registro asíncrono de historial.")
                        .contact(new Contact()
                                .name("Luis Gonzales")
                                .email("luisgonzacc@yahoo.com")));
    }
}
