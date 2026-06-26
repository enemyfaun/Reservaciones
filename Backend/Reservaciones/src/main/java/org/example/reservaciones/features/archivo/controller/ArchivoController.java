package org.example.reservaciones.features.archivo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.reservaciones.core.domain.Archivo;
import org.example.reservaciones.core.exceptions.EntityNotFoundException;
import org.example.reservaciones.features.archivo.dto.RespuestaDTO;
import org.example.reservaciones.features.archivo.service.ArchivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;

@RestController
@RequestMapping("/apiArchivos/v1/archivo")
@Tag(name = "Archivos", description = "Carga y descarga de archivos almacenados en la base de datos")
public class ArchivoController {
    @Autowired
    private ArchivoService service;

    @PostMapping("/subirArchivo")
    @Operation(
            summary = "Subir un archivo",
            description = "Almacena un archivo binario en la base de datos. Requiere estar autenticado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Archivo subido correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content)
    })
    public ResponseEntity<RespuestaDTO> subirArchivo(
            @Parameter(description = "Archivo a cargar (multipart/form-data)") @RequestParam MultipartFile archivo) throws IOException {
        service.guardarArchivoEnBaseDeDatos(archivo);
        RespuestaDTO respuestaDTO = new RespuestaDTO();
        respuestaDTO.setMensaje("Archivo subido correctamente");
        return ResponseEntity.ok(respuestaDTO);
    }

    @GetMapping("/descargarArchivo/{id}")
    @Operation(
            summary = "Descargar un archivo",
            description = "Recupera un archivo previamente almacenado por su ID y lo devuelve como adjunto. " +
                    "Requiere estar autenticado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Archivo encontrado y descargado"),
            @ApiResponse(responseCode = "404", description = "No existe un archivo con ese ID", content = @Content),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content)
    })
    public ResponseEntity<byte[]> descargarArchivo(
            @Parameter(description = "ID del archivo a descargar", example = "1") @PathVariable Long id) throws FileNotFoundException{
        Archivo archivo = service.descargarArchivo(id)
                .orElseThrow(() -> new EntityNotFoundException("Archivo con id " + id + " no encontrado"));
        return ResponseEntity.status(HttpStatus.OK)
                             .header(HttpHeaders.CONTENT_TYPE, archivo.getTipoArchivo())
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + archivo.getNombreArchivo() + "\"")
                .body(archivo.getArchivo());

    }
}
