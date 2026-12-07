package com.sena.skyheart.repository.ubicaciones;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.ubicaciones.Direccion;

import java.util.List;

public interface DireccionRepository extends JpaRepository<Direccion, Long> {

    List<Direccion> findByUsuario_Id(Long idUsuario);

}