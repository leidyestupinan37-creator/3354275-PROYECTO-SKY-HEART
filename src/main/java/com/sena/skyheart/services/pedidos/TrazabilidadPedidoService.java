package com.sena.skyheart.services.pedidos;

import java.util.List;

import com.sena.skyheart.dtos.pedidos.TrazabilidadPedidoDto;

public interface TrazabilidadPedidoService {
    List<TrazabilidadPedidoDto> listarTodos();
    List<TrazabilidadPedidoDto> buscarPorPedido(Integer idPedido);
    TrazabilidadPedidoDto buscarPorId(Integer id);
    TrazabilidadPedidoDto guardar(TrazabilidadPedidoDto dto);
     TrazabilidadPedidoDto actualizar(Integer id, TrazabilidadPedidoDto dto);
    void eliminar(Integer id);
}
