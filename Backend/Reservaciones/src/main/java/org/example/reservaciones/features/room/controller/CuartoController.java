package org.example.reservaciones.features.room.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.reservaciones.core.exceptions.CustomErrorRecord;
import org.example.reservaciones.features.room.dto.CreateCuartoDTO;
import org.example.reservaciones.features.room.dto.CuartoDTO;
import org.example.reservaciones.features.room.dto.UpdateCuartoDTO;
import org.example.reservaciones.features.room.dto.UpdateDisponibilidadDTO;
import org.example.reservaciones.features.room.service.CuartoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cuartos")
@RequiredArgsConstructor
@Tag(name = "Cuartos", description = "Operaciones CRUD para la gestión de habitaciones del hotel")
public class CuartoController {
    private final CuartoService cuartoService;

    @PostMapping
    @Operation(
            summary = "Crear un cuarto",
            description = "Registra una nueva habitación. El cuarto se crea como disponible por defecto. Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cuarto creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o el número de cuarto ya existe",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "Sin permisos (se requiere rol ADMIN)", content = @Content)
    })
    public ResponseEntity<CuartoDTO> createCuarto(@Valid @RequestBody CreateCuartoDTO dto){
        return  ResponseEntity.status(HttpStatus.CREATED).body(cuartoService.createCuarto(dto));
    }

    @GetMapping
    @Operation(
            summary = "Listar todos los cuartos",
            description = "Devuelve la lista completa de habitaciones. Accesible para roles USER y ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de cuartos obtenida"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content)
    })
    public ResponseEntity<List<CuartoDTO>> findAllCuartos(){
        return ResponseEntity.ok(cuartoService.readAllCuartos());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener un cuarto por ID",
            description = "Recupera los datos de una habitación específica. Accesible para roles USER y ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cuarto encontrado"),
            @ApiResponse(responseCode = "404", description = "No existe un cuarto con ese ID",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content)
    })
    public ResponseEntity<CuartoDTO> findCuarto(
            @Parameter(description = "ID del cuarto a consultar", example = "1") @PathVariable Long id){
        return ResponseEntity.ok(cuartoService.readById(id));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Actualizar un cuarto",
            description = "Reemplaza todos los datos de una habitación existente. Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cuarto actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o número duplicado",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "404", description = "No existe un cuarto con ese ID",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos (se requiere rol ADMIN)", content = @Content)
    })
    public ResponseEntity<CuartoDTO> updateCuarto(
            @Parameter(description = "ID del cuarto a actualizar", example = "1") @PathVariable Long id,
            @Valid @RequestBody UpdateCuartoDTO dto){
        return ResponseEntity.ok(cuartoService.updateCuarto(id, dto));
    }

    @PatchMapping("/{id}/disponibilidad")
    @Operation(
            summary = "Cambiar la disponibilidad de un cuarto",
            description = "Actualiza únicamente el estado de disponibilidad (true/false). Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Disponibilidad actualizada"),
            @ApiResponse(responseCode = "404", description = "No existe un cuarto con ese ID",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos (se requiere rol ADMIN)", content = @Content)
    })
    public ResponseEntity<CuartoDTO> updateDisponibilidad(
            @Parameter(description = "ID del cuarto", example = "1") @PathVariable Long id,
            @Valid @RequestBody UpdateDisponibilidadDTO dto){
        return ResponseEntity.ok(cuartoService.updateDisponibilidad(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Eliminar un cuarto",
            description = "Elimina una habitación por su ID. Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Cuarto eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "No existe un cuarto con ese ID",
                    content = @Content(schema = @Schema(implementation = CustomErrorRecord.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos (se requiere rol ADMIN)", content = @Content)
    })
    public ResponseEntity<Void> deleteCuarto(
            @Parameter(description = "ID del cuarto a eliminar", example = "1") @PathVariable Long id){
        cuartoService.deleteCuarto(id);
        return ResponseEntity.noContent().build();
    }
}
