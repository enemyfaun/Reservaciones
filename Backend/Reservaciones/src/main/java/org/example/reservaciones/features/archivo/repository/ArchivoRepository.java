package org.example.reservaciones.features.archivo.repository;

import org.example.reservaciones.core.domain.Archivo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArchivoRepository extends JpaRepository<Archivo, Long> {
}
