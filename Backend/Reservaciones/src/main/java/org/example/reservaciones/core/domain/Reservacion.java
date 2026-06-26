package org.example.reservaciones.core.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "reservaciones")
@Schema(description = "Reservación de una habitación realizada por un huésped")
public class Reservacion implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    @Schema(description = "Identificador único de la reservación", example = "1")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuarto_id", nullable = false)
    @Schema(description = "Cuarto reservado")
    private Cuarto cuarto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    @Schema(description = "Usuario autenticado que registró la reservación")
    private Usuario usuario;

    @Column(name = "nombre_huesped", length = 100, nullable = false)
    @Schema(description = "Nombre del huésped a cuyo nombre va la reservación (puede ser distinto del usuario que la registra)", example = "Juan Pérez")
    private String nombreHuesped;

    @Column(name = "fecha_inicio", nullable = false)
    @Schema(description = "Fecha de entrada (check-in)", example = "2026-07-01")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    @Schema(description = "Fecha de salida (check-out)", example = "2026-07-05")
    private LocalDate fechaFin;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    @Schema(description = "Estado actual de la reservación", example = "PENDIENTE")
    private EstadoReservacion estado;

    @Column(name = "precio_total", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Costo total calculado (precio por noche × número de noches)", example = "6000.00")
    private BigDecimal precioTotal;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    @Schema(description = "Fecha y hora en que se registró la reservación")
    private LocalDateTime fechaCreacion;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
    }
}
