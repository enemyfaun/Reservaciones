package org.example.reservaciones.features.reservacion.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.example.reservaciones.core.domain.EstadoReservacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Datos de una reservación devueltos por la API")
public record ReservacionDTO(
        @Schema(description = "Identificador único de la reservación", example = "1")
        Long id,
        @Schema(description = "ID del cuarto reservado", example = "1")
        Long cuartoId,
        @Schema(description = "Número del cuarto reservado", example = "101")
        int numeroCuarto,
        @Schema(description = "Tipo del cuarto reservado", example = "Suite Presidencial")
        String tipoCuarto,
        @Schema(description = "Nombre del huésped", example = "Juan Pérez")
        String nombreHuesped,
        @Schema(description = "Usuario autenticado que registró la reservación", example = "admin")
        String usuarioRegistro,
        @Schema(description = "Fecha de entrada", example = "2026-07-01")
        LocalDate fechaInicio,
        @Schema(description = "Fecha de salida", example = "2026-07-05")
        LocalDate fechaFin,
        @Schema(description = "Estado de la reservación", example = "PENDIENTE")
        EstadoReservacion estado,
        @Schema(description = "Costo total de la estancia", example = "6000.00")
        BigDecimal precioTotal,
        @Schema(description = "Fecha de registro de la reservación")
        LocalDateTime fechaCreacion
) {
}
