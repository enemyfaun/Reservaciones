package org.example.reservaciones.features.reservacion.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.reservaciones.core.domain.Cuarto;
import org.example.reservaciones.core.domain.EstadoReservacion;
import org.example.reservaciones.core.domain.Reservacion;
import org.example.reservaciones.core.domain.Usuario;
import org.example.reservaciones.core.exceptions.BussinessValidationException;
import org.example.reservaciones.core.exceptions.EntityNotFoundException;
import org.example.reservaciones.features.auth.repository.UsuarioRepository;
import org.example.reservaciones.features.reservacion.dto.CreateReservacionDTO;
import org.example.reservaciones.features.reservacion.dto.ReservacionDTO;
import org.example.reservaciones.features.reservacion.dto.UpdateEstadoDTO;
import org.example.reservaciones.features.reservacion.repository.ReservacionRepository;
import org.example.reservaciones.features.reservacion.service.ReservacionService;
import org.example.reservaciones.features.room.repository.CuartoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservacionServiceImpl implements ReservacionService {

    private final ReservacionRepository reservacionRepository;
    private final CuartoRepository cuartoRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public ReservacionDTO createReservacion(CreateReservacionDTO dto, String username) {
        if (!dto.fechaFin().isAfter(dto.fechaInicio())) {
            throw new BussinessValidationException("La fecha de fin debe ser posterior a la fecha de inicio");
        }

        Cuarto cuarto = cuartoRepository.findById(dto.cuartoId())
                .orElseThrow(() -> new EntityNotFoundException("Cuarto con id " + dto.cuartoId() + " no encontrado"));

        if (!cuarto.isDisponible()) {
            throw new BussinessValidationException("El cuarto " + cuarto.getNumero() + " no está disponible");
        }

        List<?> conflictos = reservacionRepository.findConflictos(dto.cuartoId(), dto.fechaInicio(), dto.fechaFin());
        if (!conflictos.isEmpty()) {
            throw new BussinessValidationException(
                    "El cuarto ya tiene una reservación activa en el periodo seleccionado");
        }

        // Usuario autenticado que registra la reservación
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Usuario '" + username + "' no encontrado"));

        // Si no se especifica un huésped, la reservación va a nombre del propio usuario
        String nombreHuesped = (dto.nombreHuesped() == null || dto.nombreHuesped().isBlank())
                ? usuario.getUsername()
                : dto.nombreHuesped().trim();

        long noches = ChronoUnit.DAYS.between(dto.fechaInicio(), dto.fechaFin());
        BigDecimal precioTotal = cuarto.getPrecio().multiply(BigDecimal.valueOf(noches));

        Reservacion reservacion = Reservacion.builder()
                .cuarto(cuarto)
                .usuario(usuario)
                .nombreHuesped(nombreHuesped)
                .fechaInicio(dto.fechaInicio())
                .fechaFin(dto.fechaFin())
                .estado(EstadoReservacion.PENDIENTE)
                .precioTotal(precioTotal)
                .build();

        return mapearADto(reservacionRepository.save(reservacion));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservacionDTO> readAll() {
        return reservacionRepository.findAll()
                .stream()
                .map(this::mapearADto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservacionDTO> readByEstado(EstadoReservacion estado) {
        return reservacionRepository.findByEstado(estado)
                .stream()
                .map(this::mapearADto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservacionDTO> readByCuarto(Long cuartoId) {
        if (!cuartoRepository.existsById(cuartoId)) {
            throw new EntityNotFoundException("Cuarto con id " + cuartoId + " no encontrado");
        }
        return reservacionRepository.findByCuartoId(cuartoId)
                .stream()
                .map(this::mapearADto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReservacionDTO readById(Long id) {
        return reservacionRepository.findById(id)
                .map(this::mapearADto)
                .orElseThrow(() -> new EntityNotFoundException("Reservación con id " + id + " no encontrada"));
    }

    @Override
    @Transactional
    public ReservacionDTO updateEstado(Long id, UpdateEstadoDTO dto) {
        Reservacion reservacion = reservacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reservación con id " + id + " no encontrada"));

        if (reservacion.getEstado() == EstadoReservacion.CANCELADA) {
            throw new BussinessValidationException("No se puede modificar una reservación cancelada");
        }

        reservacion.setEstado(dto.estado());

        // La disponibilidad del cuarto refleja el estado de la reservación:
        // al confirmar se ocupa; al volver a pendiente o cancelar se libera.
        Cuarto cuarto = reservacion.getCuarto();
        switch (dto.estado()) {
            case CONFIRMADA -> cuarto.setDisponible(false);
            case PENDIENTE, CANCELADA -> cuarto.setDisponible(true);
        }
        cuartoRepository.save(cuarto);

        return mapearADto(reservacionRepository.save(reservacion));
    }

    @Override
    @Transactional
    public void cancelarReservacion(Long id) {
        Reservacion reservacion = reservacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reservación con id " + id + " no encontrada"));

        if (reservacion.getEstado() == EstadoReservacion.CANCELADA) {
            throw new BussinessValidationException("La reservación ya está cancelada");
        }

        reservacion.setEstado(EstadoReservacion.CANCELADA);

        // Al cancelar se libera el cuarto para que pueda reservarse de nuevo.
        Cuarto cuarto = reservacion.getCuarto();
        cuarto.setDisponible(true);
        cuartoRepository.save(cuarto);

        reservacionRepository.save(reservacion);
    }

    private ReservacionDTO mapearADto(Reservacion r) {
        return new ReservacionDTO(
                r.getId(),
                r.getCuarto().getId(),
                r.getCuarto().getNumero(),
                r.getCuarto().getTipo(),
                r.getNombreHuesped(),
                r.getUsuario() != null ? r.getUsuario().getUsername() : null,
                r.getFechaInicio(),
                r.getFechaFin(),
                r.getEstado(),
                r.getPrecioTotal(),
                r.getFechaCreacion()
        );
    }
}
