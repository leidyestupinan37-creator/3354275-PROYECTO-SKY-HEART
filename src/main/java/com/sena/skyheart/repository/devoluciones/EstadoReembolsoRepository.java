package com.sena.skyheart.repository.devoluciones;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.devoluciones.EstadoReembolso;

import java.util.Optional;

public interface EstadoReembolsoRepository extends JpaRepository<EstadoReembolso, Integer> {
    Optional<EstadoReembolso> findByNombre(String nombre);
}
