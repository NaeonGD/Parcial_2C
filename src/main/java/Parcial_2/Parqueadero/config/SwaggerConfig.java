package Parcial_2.Parqueadero.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API - Sistema de Parqueadero")
                .description("API REST para la gestión de entradas y salidas del parqueadero. " +
                             "Permite administrar vehículos, usuarios y tipos de vehículos. " +
                             "Roles disponibles: ADMINISTRADOR, ACOMODADOR, CLIENTE.")
                .version("1.0.0")
                .contact(new Contact()
                    .name("Sistema Parqueadero")
                    .email("admin@parqueadero.com")))
            .addSecurityItem(new SecurityRequirement().addList("basicAuth"))
            .components(new Components()
                .addSecuritySchemes("basicAuth",
                    new SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("basic")
                        .description("Autenticación básica con username y password")));
    }
}
