package org.example.reservaciones.features.room.service;

import org.example.reservaciones.features.room.dto.CreateCuartoDTO;
import org.example.reservaciones.features.room.dto.CuartoDTO;
import org.example.reservaciones.features.room.dto.UpdateCuartoDTO;
import org.example.reservaciones.features.room.dto.UpdateDisponibilidadDTO;

import java.util.List;

public interface CuartoService {
    CuartoDTO createCuarto(CreateCuartoDTO dto);
    List<CuartoDTO> readAllCuartos();
    CuartoDTO readById(Long id);
    CuartoDTO updateCuarto(Long id, UpdateCuartoDTO dto);

    /***
     *
     * @param id identificador del cuarto
     * @param dto objeto que contiene el nuevo estatus de la disponibilidad
     * @return (@link CuartoDTO) actualizado
     */
    CuartoDTO updateDisponibilidad(Long id, UpdateDisponibilidadDTO dto);
    void  deleteCuarto(Long id);
}
