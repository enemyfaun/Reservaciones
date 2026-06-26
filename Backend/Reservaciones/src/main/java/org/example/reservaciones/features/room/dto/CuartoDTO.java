package org.example.reservaciones.features.room.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/***
 * DTO que va a representar la información que se muestra al recuperar una habitación
 * @param id
 * @param tipo
 * @param numero
 * @param precio
 * @param numeroCamas
 * @param disponible
 */

@Schema(description = "Datos de una habitación devueltos por la API")
public record CuartoDTO(
        @Schema(description = "Identificador único del cuarto", example = "1")
        Long id,
        @Schema(description = "Tipo de habitación", example = "Suite Presidencial")
        String tipo,
        @Schema(description = "Número único del cuarto", example = "101")
        int numero,
        @Schema(description = "Precio por noche", example = "1500.00")
        BigDecimal precio,
        @Schema(description = "Cantidad de camas", example = "2")
        int numeroCamas,
        @Schema(description = "Disponibilidad del cuarto", example = "true")
        boolean disponible
) {
}
