package org.example.reservaciones.features.room.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.reservaciones.core.domain.Cuarto;
import org.example.reservaciones.core.exceptions.BussinessValidationException;
import org.example.reservaciones.core.exceptions.EntityNotFoundException;
import org.example.reservaciones.features.room.dto.CreateCuartoDTO;
import org.example.reservaciones.features.room.dto.CuartoDTO;
import org.example.reservaciones.features.room.dto.UpdateCuartoDTO;
import org.example.reservaciones.features.room.dto.UpdateDisponibilidadDTO;
import org.example.reservaciones.features.room.repository.CuartoRepository;
import org.example.reservaciones.features.room.service.CuartoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CuartoServiceImpl implements CuartoService {

    @Autowired
    private final CuartoRepository cuartoRepository;

    @Override
    @Transactional
    public CuartoDTO createCuarto(CreateCuartoDTO dto) {
        //Validar que el cuarto no se repita
        if(cuartoRepository.findByNumero(dto.numero()).isPresent()){
            throw new BussinessValidationException("El número de cuarto "
                           + dto.numero() + " ya existe");
        }
        Cuarto cuarto = mapearAEntidad(dto);
        cuarto.setDisponible(true);
        Cuarto cuartoGuardado = cuartoRepository.save(cuarto);
        return mapearADto(cuartoGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CuartoDTO> readAllCuartos() {
        return cuartoRepository.findAll()
                .stream()
                .map(this::mapearADto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CuartoDTO readById(Long id) {
        return cuartoRepository.findById(id)
                .map(this::mapearADto)
                .orElseThrow(() -> new EntityNotFoundException("Cuarto con id " + id + " no encontrado"));
    }

    //PUT
    @Override
    @Transactional
    public CuartoDTO updateCuarto(Long id, UpdateCuartoDTO dto) {
        Cuarto cuarto = cuartoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cuarto con id " + id + " no encontrado"));

        // Si cambia el número, validar que no colisione con otro cuarto existente
        if(dto.numero() != null && dto.numero() != cuarto.getNumero()){
            if(cuartoRepository.findByNumero(dto.numero()).isPresent()){
                throw new BussinessValidationException("El número de cuarto "
                        + dto.numero() + " ya existe");
            }
            cuarto.setNumero(dto.numero());
        }

        cuarto.setTipo(dto.tipo());
        cuarto.setPrecio(dto.precio());
        cuarto.setNumeroCamas(dto.numeroCamas());

        return mapearADto(cuartoRepository.save(cuarto));
    }

    //PATCH
    @Override
    @Transactional
    public CuartoDTO updateDisponibilidad(Long id, UpdateDisponibilidadDTO dto) {
        Cuarto cuarto = cuartoRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Cuarto con id " + id + " no encontrado"));
        cuarto.setDisponible(dto.disponible());
        return mapearADto(cuartoRepository.save(cuarto));
    }

    @Override
    @Transactional
    public void deleteCuarto(Long id) {
        if(!cuartoRepository.existsById(id)){
            throw new EntityNotFoundException("No fue posible eliminar el cuarto con id " + id + " porque no existe");
        }
        cuartoRepository.deleteById(id);
    }

    private Cuarto mapearAEntidad(CreateCuartoDTO dto) {
        if(dto == null) return null;

        Cuarto cuarto = new Cuarto();
        cuarto.setTipo(dto.tipo());
        cuarto.setNumero(dto.numero());
        cuarto.setPrecio(dto.precio());
        cuarto.setNumeroCamas(dto.numeroCamas());
        return cuarto;
    }

    private CuartoDTO mapearADto(Cuarto entidad){
        if(entidad == null) return null;
        return new CuartoDTO(
                entidad.getId(),
                entidad.getTipo(),
                entidad.getNumero(),
                entidad.getPrecio(),
                entidad.getNumeroCamas(),
                entidad.isDisponible()
        );
    }
}
