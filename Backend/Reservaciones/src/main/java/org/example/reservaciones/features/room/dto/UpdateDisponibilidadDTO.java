package org.example.reservaciones.features.room.dto;

import jakarta.validation.constraints.NotNull;

public record UpdateDisponibilidadDTO(
        @NotNull(message = "El campo disponible es obligatorio")
        Boolean disponible
) {
}
