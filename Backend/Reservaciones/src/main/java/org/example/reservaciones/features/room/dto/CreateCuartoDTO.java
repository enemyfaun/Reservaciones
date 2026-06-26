package org.example.reservaciones.features.room.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/***
 * DTO utilizado para la creaci[on de un nuevo cuarto
 * estaclase inclue las diversas validaciones
 * para asegurar la integridad de los datos antes de persistirlos
 * @param tipo indica el tipo de habitación (sencilla, doble, suite presidencial)
 * @param numero
 * @param precio
 * @param numeroCamas
 */
public record CreateCuartoDTO(
        @Schema(example = "Suite Presidencial", description = "Tipo de la habitación")
        @NotBlank(message = "El tipo de cuarto es obligatorio")
        @Size(min = 4, max = 50, message = "El tipo de cuarto debe tener entre 4 y 50 caracteres")
        String tipo,
        @NotNull(message = "El número de cuarto es obligatorio")
        @Positive(message = "El número de cuarto debe ser un valor positivo")
        Integer numero,
        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser un valor positivo")
        @Digits(integer = 8, fraction = 2, message = "El precio no puede tener más de 8 dígitos enteros y 2 decimales")
        BigDecimal precio,
        @Min(value = 1, message = "El número de camas debe ser al menos 1")
        int numeroCamas
) {
}
