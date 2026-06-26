package org.example.reservaciones.features.reservacion.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import org.example.reservaciones.core.domain.EstadoReservacion;

public record UpdateEstadoDTO(
        @Schema(description = "Nuevo estado de la reservación", example = "CONFIRMADA")
        @NotNull(message = "El estado es obligatorio")
        EstadoReservacion estado
) {
}
