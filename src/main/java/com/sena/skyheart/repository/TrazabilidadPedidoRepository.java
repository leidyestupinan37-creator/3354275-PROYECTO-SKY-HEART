package com.sena.skyheart.repository;

import com.sena.skyheart.models.TrazabilidadPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TrazabilidadPedidoRepository extends JpaRepository<TrazabilidadPedido, Integer> {

    @Query("SELECT t FROM TrazabilidadPedido t WHERE t.pedido.id_pedido = :idPedido")
    List<TrazabilidadPedido> findByPedido_IdPedido(@Param("idPedido") Integer idPedido);
}