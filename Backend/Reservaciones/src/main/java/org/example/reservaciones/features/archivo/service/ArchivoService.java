package org.example.reservaciones.features.archivo.service;

import org.example.reservaciones.core.domain.Archivo;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Optional;

public interface ArchivoService {
    //Almacenar Archivos en la Base de Datos
    Archivo guardarArchivoEnBaseDeDatos(MultipartFile file) throws IOException;

    Optional<Archivo> descargarArchivo(Long id) throws FileNotFoundException;
}
