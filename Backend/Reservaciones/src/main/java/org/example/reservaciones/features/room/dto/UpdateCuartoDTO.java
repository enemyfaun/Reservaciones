package org.example.reservaciones.features.room.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record UpdateCuartoDTO(
        @NotBlank(message = "El tipo de cuarto es obligatorio")
        @Size(min = 4, max = 50, message = "El tipo de cuarto debe tener entre 4 y 50 caracteres")
        String tipo,
        @NotNull(message = "El número de cuarto es obligatorio")
        @Positive(message = "El número de cuarto debe ser un valor positivo")
        Integer numero,
        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser un valor positivo")
        @Digits(integer = 8, fraction = 2, message = "El precio no puede tener más de 8 dígitos enteros y 2 decimales") BigDecimal precio,
        @Min(value = 1, message = "El número de camas debe ser al menos 1")
        int numeroCamas
) {
}
