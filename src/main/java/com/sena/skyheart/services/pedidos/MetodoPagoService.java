
package com.sena.skyheart.services.pedidos;

import java.util.List;

import com.sena.skyheart.dtos.pedidos.MetodoPagoDto;

public interface MetodoPagoService {

    // Registrar un nuevo método de pago
    MetodoPagoDto guardar(MetodoPagoDto metodoPagoDto);

    // Listar todos los métodos de pago
    List<MetodoPagoDto> listarTodos();

    // Consultar método de pago por ID
    MetodoPagoDto buscarPorId(Integer id);

    // Actualizar método de pago
    MetodoPagoDto actualizar(Integer id, MetodoPagoDto metodoPagoDto);

    // Eliminar método de pago
    void eliminar(Integer id);
}
