package com.sena.skyheart.repository.pedidos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.pedidos.MetodoPago;

public interface MetodoPagoRepository extends JpaRepository<MetodoPago, Integer> {

}