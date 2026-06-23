package com.petshop.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class OpenApiConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }

    @Bean
    public OpenAPI petshopOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PetShop API")
                        .description("API REST para gerenciamento de petshop — clientes, pets, funcionários, serviços, agendamentos e histórico de atendimentos.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("PetShop Dev Team")
                                .email("dev@petshop.com")));
    }
}