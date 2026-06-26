package org.example.reservaciones.features.reservacion.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateReservacionDTO(
        @Schema(description = "ID del cuarto a reservar", example = "1")
        @NotNull(message = "El ID del cuarto es obligatorio")
        @Positive(message = "El ID del cuarto debe ser positivo")
        Long cuartoId,

        @Schema(description = "Nombre del huésped a cuyo nombre va la reservación. Opcional: si se deja vacío, " +
                "se usa el nombre del usuario autenticado que registra la reservación.", example = "Juan Pérez")
        @Size(max = 100, message = "El nombre del huésped no puede exceder 100 caracteres")
        String nombreHuesped,

        @Schema(description = "Fecha de inicio de la reservación", example = "2026-07-01")
        @NotNull(message = "La fecha de inicio es obligatoria")
        @Future(message = "La fecha de inicio debe ser futura")
        LocalDate fechaInicio,

        @Schema(description = "Fecha de fin de la reservación", example = "2026-07-05")
        @NotNull(message = "La fecha de fin es obligatoria")
        @Future(message = "La fecha de fin debe ser futura")
        LocalDate fechaFin
) {
}
