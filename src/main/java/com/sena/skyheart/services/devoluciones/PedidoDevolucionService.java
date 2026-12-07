package com.sena.skyheart.services.devoluciones;

import java.util.List;

import com.sena.skyheart.dtos.devoluciones.PedidoDevolucionDto;

public interface PedidoDevolucionService {

    // Registrar una nueva devolución
    PedidoDevolucionDto guardar(PedidoDevolucionDto pedidoDevolucionDto);

    // Listar todas las devoluciones
    List<PedidoDevolucionDto> listarTodos();

    // Consultar devolución por ID
    PedidoDevolucionDto buscarPorId(Integer id);

    // Actualizar devolución
    PedidoDevolucionDto actualizar(Integer id, PedidoDevolucionDto pedidoDevolucionDto);

    // Eliminar devolución
    void eliminar(Integer id);

    // Procesar devolución
    PedidoDevolucionDto procesarDevolucion(Integer id);
}