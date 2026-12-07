package com.sena.skyheart.repository.ubicaciones;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.ubicaciones.Ciudad;

public interface CiudadRepository extends JpaRepository<Ciudad, String> {

    List<Ciudad> findByDepartamentoCodigo(String codigo);

}