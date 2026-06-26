package org.example.reservaciones.core.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiConfig {

    @Bean
    public OpenAPI myOpenAPI() {
        final String schemeName = "basicAuth";
        return new OpenAPI()
                .info(new Info()
                        .title("API para la Gestión de Reservaciones")
                        .version("1.0")
                        .description("API REST para la Gestión de Cuartos y Reservaciones\n\n" +
                                "**Roles disponibles:**\n" +
                                "- `ADMIN` (admin / ipn2026): acceso completo\n" +
                                "- `USER` (huesped / escom2026): puede consultar cuartos y crear/ver reservaciones")
                        .contact(new Contact()
                                .name("Gerardo")
                                .email("zamora.jimenez.gerardo.miguel@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")))
                .addSecurityItem(new SecurityRequirement().addList(schemeName))
                .components(new Components()
                        .addSecuritySchemes(schemeName, new SecurityScheme()
                                .name(schemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("basic")));
    }
}
