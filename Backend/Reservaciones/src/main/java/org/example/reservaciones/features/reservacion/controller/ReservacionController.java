package org.example.reservaciones.features.reservacion.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.reservaciones.core.domain.EstadoReservacion;
import org.example.reservaciones.core.exceptions.CustomErrorRecord;
import org.example.reservaciones.features.reservacion.dto.CreateReservacionDTO;
import org.example.reservaciones.features.reservacion.dto.ReservacionDTO;
import org.example.reservaciones.features.reservacion.dto.UpdateEstadoDTO;
import org.example.reservaciones.features.reservacion.service.ReservacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservaciones")
@RequiredArgsConstructor
@Tag(name = "Reservaciones", description = "Operaciones para la gestión de reservaciones de habitaciones")
public class ReservacionController {

    private final ReservacionService reservacionService;

    @PostMapping
    @Operation(
            summary = "Crear una reservación",
            description = "Crea una reservación para un cuarto disponible. El usuario autenticado queda registrado " +
                    "como quien hace la reservación; el campo 'nombreHuesped' es opcional y permite reservar a " +
                    "nombre de otra persona (si se omite, se usa el nombre del usuario autenticado). Valida que el " +
                    "cuarto exista, esté disponible y que no haya conflicto de fechas. El precio total se calcula " +
                    "automáticamente. Accesible para roles USER y ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Reservación creada correctamente"),
            @ApiResponse(responseCode = "400", description = "Fechas inválidas, cuarto no disponible o con conflicto",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "404", description = "El cuarto indicado no existe",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content)
    })
    public ResponseEntity<ReservacionDTO> createReservacion(
            @Valid @RequestBody CreateReservacionDTO dto,
            Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reservacionService.createReservacion(dto, authentication.getName()));
    }

    @GetMapping
    @Operation(
            summary = "Listar reservaciones",
            description = "Devuelve todas las reservaciones. Si se indica el parámetro 'estado', filtra por ese " +
                    "estado. Accesible para roles USER y ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de reservaciones obtenida"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content)
    })
    public ResponseEntity<List<ReservacionDTO>> findAll(
            @Parameter(description = "Filtro opcional por estado de la reservación", example = "PENDIENTE")
            @RequestParam(required = false) EstadoReservacion estado) {
        if (estado != null) {
            return ResponseEntity.ok(reservacionService.readByEstado(estado));
        }
        return ResponseEntity.ok(reservacionService.readAll());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener una reservación por ID",
            description = "Recupera los datos de una reservación específica. Accesible para roles USER y ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reservación encontrada"),
            @ApiResponse(responseCode = "404", description = "No existe una reservación con ese ID",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content)
    })
    public ResponseEntity<ReservacionDTO> findById(
            @Parameter(description = "ID de la reservación", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(reservacionService.readById(id));
    }

    @GetMapping("/cuarto/{cuartoId}")
    @Operation(
            summary = "Listar reservaciones de un cuarto",
            description = "Devuelve todas las reservaciones asociadas a un cuarto específico. Accesible para roles " +
                    "USER y ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de reservaciones del cuarto obtenida"),
            @ApiResponse(responseCode = "404", description = "El cuarto indicado no existe",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content)
    })
    public ResponseEntity<List<ReservacionDTO>> findByCuarto(
            @Parameter(description = "ID del cuarto", example = "1") @PathVariable Long cuartoId) {
        return ResponseEntity.ok(reservacionService.readByCuarto(cuartoId));
    }

    @PatchMapping("/{id}/estado")
    @Operation(
            summary = "Actualizar el estado de una reservación",
            description = "Cambia el estado de una reservación (PENDIENTE, CONFIRMADA, CANCELADA). No se permite " +
                    "modificar una reservación ya cancelada. Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estado actualizado"),
            @ApiResponse(responseCode = "400", description = "La reservación está cancelada y no puede modificarse",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "404", description = "No existe una reservación con ese ID",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos (se requiere rol ADMIN)", content = @Content)
    })
    public ResponseEntity<ReservacionDTO> updateEstado(
            @Parameter(description = "ID de la reservación", example = "1") @PathVariable Long id,
            @Valid @RequestBody UpdateEstadoDTO dto) {
        return ResponseEntity.ok(reservacionService.updateEstado(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Cancelar una reservación",
            description = "Marca la reservación como CANCELADA (cancelación lógica, no se elimina de la base de " +
                    "datos). Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Reservación cancelada correctamente"),
            @ApiResponse(responseCode = "400", description = "La reservación ya estaba cancelada",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "404", description = "No existe una reservación con ese ID",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos (se requiere rol ADMIN)", content = @Content)
    })
    public ResponseEntity<Void> cancelar(
            @Parameter(description = "ID de la reservación a cancelar", example = "1") @PathVariable Long id) {
        reservacionService.cancelarReservacion(id);
        return ResponseEntity.noContent().build();
    }
}
