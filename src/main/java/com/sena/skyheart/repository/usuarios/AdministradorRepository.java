package com.sena.skyheart.repository.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.usuarios.Administrador;

public interface AdministradorRepository extends JpaRepository<Administrador, Long> {

}
