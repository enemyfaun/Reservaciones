package org.example.reservaciones.features.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Datos del usuario autenticado en la sesión actual")
public record UsuarioActualDTO(
        @Schema(description = "Nombre de usuario autenticado", example = "admin")
        String username,
        @Schema(description = "Roles asignados al usuario", example = "[\"ROLE_ADMIN\"]")
        List<String> roles
) {
}
