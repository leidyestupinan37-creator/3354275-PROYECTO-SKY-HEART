package com.sena.skyheart.repository.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.usuarios.TiposCliente;

public interface TipoClienteRepository extends JpaRepository<TiposCliente, Integer> {

}