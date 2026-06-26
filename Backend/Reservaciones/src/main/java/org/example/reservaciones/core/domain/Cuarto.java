package org.example.reservaciones.core.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="rooms")
@Schema(description = "Habitación/Cuarto del hotel disponible para reservación")
public class Cuarto implements Serializable {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id", nullable=false)
    @Schema(description = "Identificador único del cuarto", example = "1")
    private Long id;
    @Column(name = "tipo", length = 50, nullable = false)
    @Schema(description = "Tipo de habitación", example = "Suite Presidencial")
    private String tipo;
    @Column(nullable = false, unique = true)
    @Schema(description = "Número único del cuarto", example = "101")
    private int numero;
    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Precio por noche", example = "1500.00")
    private BigDecimal precio;
    @Column(name = "numeroCamas", nullable = false)
    @Schema(description = "Cantidad de camas en la habitación", example = "2")
    private int numeroCamas;
    @Column(name = "disponible", nullable = false)
    @Schema(description = "Indica si el cuarto está disponible para reservar", example = "true")
    private boolean disponible;
}
