package com.sena.skyheart.repository.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.usuarios.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}