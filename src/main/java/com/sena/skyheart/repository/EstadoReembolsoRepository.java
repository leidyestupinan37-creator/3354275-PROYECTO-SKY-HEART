package com.sena.skyheart.repository;

import com.sena.skyheart.models.EstadoReembolso;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstadoReembolsoRepository extends JpaRepository<EstadoReembolso, Integer> {
    Optional<EstadoReembolso> findByNombre(String nombre);
}
