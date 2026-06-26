package org.example.reservaciones.core.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="Archivo")
@Schema(description = "Archivo binario almacenado en la base de datos")
public class Archivo implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del archivo", example = "1")
    private Long idArchivo;
    @Schema(description = "Nombre original del archivo", example = "comprobante.pdf")
    private String nombreArchivo;
    @Schema(description = "Tipo MIME del archivo", example = "application/pdf")
    private String tipoArchivo;
    @Lob
    @Column(length = 16000000)
    @Schema(description = "Contenido binario del archivo")
    private byte[] archivo;
}
