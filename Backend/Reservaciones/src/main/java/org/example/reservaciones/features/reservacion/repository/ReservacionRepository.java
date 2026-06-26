package org.example.reservaciones.features.reservacion.repository;

import org.example.reservaciones.core.domain.EstadoReservacion;
import org.example.reservaciones.core.domain.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservacionRepository extends JpaRepository<Reservacion, Long> {

    List<Reservacion> findByEstado(EstadoReservacion estado);

    List<Reservacion> findByCuartoId(Long cuartoId);

    @Query("""
        SELECT r FROM Reservacion r
        WHERE r.cuarto.id = :cuartoId
          AND r.estado <> 'CANCELADA'
          AND r.fechaFin > :inicio
          AND r.fechaInicio < :fin
    """)
    List<Reservacion> findConflictos(@Param("cuartoId") Long cuartoId,
                                     @Param("inicio") LocalDate inicio,
                                     @Param("fin") LocalDate fin);
}
