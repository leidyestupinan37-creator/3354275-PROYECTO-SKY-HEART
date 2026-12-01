package com.sena.skyheart.repository;

import com.sena.skyheart.models.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface DireccionRepository extends JpaRepository<Direccion, Long> {
    List<Direccion> findByUsuario_IdUsuario(Long idUsuario);
}