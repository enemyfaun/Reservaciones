package org.example.reservaciones.features.auth.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.reservaciones.features.auth.dto.UsuarioActualDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Autenticación y Seguridad",
        description = "Endpoints relacionados con la autenticación. La API usa HTTP Basic Auth: " +
                "envía usuario y contraseña en cada petición (botón 'Authorize' en Swagger UI). " +
                "Usuarios de prueba: admin/ipn2026 (ROLE_ADMIN), huesped/escom2026 (ROLE_USER).")
public class AuthController {

    @GetMapping("/me")
    @Operation(
            summary = "Verificar sesión actual",
            description = "Devuelve el usuario autenticado y sus roles. Útil para comprobar que las credenciales " +
                    "Basic Auth son válidas y qué permisos tiene el usuario. Requiere estar autenticado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario autenticado correctamente"),
            @ApiResponse(responseCode = "401", description = "Credenciales ausentes o inválidas", content = @Content)
    })
    public ResponseEntity<UsuarioActualDTO> usuarioActual(Authentication authentication) {
        List<String> roles = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        return ResponseEntity.ok(new UsuarioActualDTO(authentication.getName(), roles));
    }
}
