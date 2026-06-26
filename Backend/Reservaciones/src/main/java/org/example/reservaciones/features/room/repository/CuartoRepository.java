package org.example.reservaciones.features.room.repository;

import org.example.reservaciones.core.domain.Cuarto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CuartoRepository extends JpaRepository<Cuarto, Long> {
    Optional<Cuarto> findByNumero(int numero);

}
