package com.sena.skyheart.repository.pedidos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.pedidos.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

}