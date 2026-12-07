package com.sena.skyheart.repository.devoluciones;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.skyheart.models.devoluciones.PedidoDevolucion;

@Repository
public interface PedidoDevolucionRepository extends JpaRepository<PedidoDevolucion, Integer> {
}