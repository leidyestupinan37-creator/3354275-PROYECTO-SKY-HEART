package com.sena.skyheart.repository.usuarios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.auth.Rol;

public interface RolRepository extends JpaRepository<Rol, Byte> {

    Optional<Rol> findByNombre(String nombre);
}