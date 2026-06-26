package org.example.reservaciones.features.reservacion.service;

import org.example.reservaciones.core.domain.EstadoReservacion;
import org.example.reservaciones.features.reservacion.dto.CreateReservacionDTO;
import org.example.reservaciones.features.reservacion.dto.ReservacionDTO;
import org.example.reservaciones.features.reservacion.dto.UpdateEstadoDTO;

import java.util.List;

public interface ReservacionService {
    ReservacionDTO createReservacion(CreateReservacionDTO dto, String username);
    List<ReservacionDTO> readAll();
    List<ReservacionDTO> readByEstado(EstadoReservacion estado);
    List<ReservacionDTO> readByCuarto(Long cuartoId);
    ReservacionDTO readById(Long id);
    ReservacionDTO updateEstado(Long id, UpdateEstadoDTO dto);
    void cancelarReservacion(Long id);
}
