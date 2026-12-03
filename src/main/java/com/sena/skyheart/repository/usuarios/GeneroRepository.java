package com.sena.skyheart.repository.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.usuarios.Genero;


public interface GeneroRepository extends JpaRepository<Genero, Integer> {
}