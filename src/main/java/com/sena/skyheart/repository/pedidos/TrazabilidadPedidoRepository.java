
package com.sena.skyheart.repository.pedidos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sena.skyheart.models.pedidos.TrazabilidadPedido;

import java.util.List;

public interface TrazabilidadPedidoRepository extends JpaRepository<TrazabilidadPedido, Integer> {

    @Query("SELECT t FROM TrazabilidadPedido t WHERE t.pedido.id_pedido = :idPedido")
    List<TrazabilidadPedido> buscarPorPedido(@Param("idPedido") Integer idPedido);
}
