package org.example.reservaciones.features.archivo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Respuesta genérica de las operaciones de archivos")
public class RespuestaDTO {
    @Schema(description = "Mensaje informativo del resultado", example = "Archivo subido correctamente")
    private String mensaje;
}
