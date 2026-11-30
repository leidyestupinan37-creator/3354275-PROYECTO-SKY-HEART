package com.sena.skyheart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.skyheart.models.PedidoDevolucion;

@Repository
public interface PedidoDevolucionRepository extends JpaRepository<PedidoDevolucion, Integer> {
}