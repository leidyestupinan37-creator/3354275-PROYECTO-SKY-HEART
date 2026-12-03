package com.sena.skyheart.repository.catalogo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.catalogo.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
