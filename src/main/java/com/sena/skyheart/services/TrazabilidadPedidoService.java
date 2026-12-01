package com.sena.skyheart.services;

import com.sena.skyheart.dtos.TrazabilidadPedidoDto;
import java.util.List;

public interface TrazabilidadPedidoService {
    List<TrazabilidadPedidoDto> listarTodos();
    List<TrazabilidadPedidoDto> buscarPorPedido(Integer idPedido);
    TrazabilidadPedidoDto buscarPorId(Integer id);
    TrazabilidadPedidoDto guardar(TrazabilidadPedidoDto dto);
     TrazabilidadPedidoDto actualizar(Integer id, TrazabilidadPedidoDto dto);
    void eliminar(Integer id);
}
