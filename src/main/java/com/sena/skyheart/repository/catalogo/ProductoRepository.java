package com.sena.skyheart.repository.catalogo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.catalogo.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
