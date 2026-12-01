package com.sena.skyheart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.Direccion;

public interface DireccionRepository extends JpaRepository<Direccion, Long> {

    // Cambia findByUsuario_IdUsuario por:
    List<Direccion> findByUsuarioId(Long id); 
    // (También funciona findByUsuario_Id(Long id))
}