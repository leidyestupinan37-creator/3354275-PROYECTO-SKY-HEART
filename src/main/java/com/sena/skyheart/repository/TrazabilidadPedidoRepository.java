package com.sena.skyheart.repository;

import com.sena.skyheart.models.TrazabilidadPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface TrazabilidadPedidoRepository extends JpaRepository<TrazabilidadPedido, Integer> {
    List<TrazabilidadPedido> findByPedido_IdPedido(Integer idPedido);
}
