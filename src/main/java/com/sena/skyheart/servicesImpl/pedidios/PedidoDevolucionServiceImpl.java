
package com.sena.skyheart.servicesImpl.pedidios;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.devoluciones.PedidoDevolucionDto;
import com.sena.skyheart.mappers.devoluciones.PedidoDevolucionMapper;
import com.sena.skyheart.models.devoluciones.PedidoDevolucion;
import com.sena.skyheart.repository.devoluciones.PedidoDevolucionRepository;
import com.sena.skyheart.services.devoluciones.PedidoDevolucionService;

@Service
@RequiredArgsConstructor
public class PedidoDevolucionServiceImpl implements PedidoDevolucionService {

    private final PedidoDevolucionRepository pedidoDevolucionRepository;
    private final PedidoDevolucionMapper pedidoDevolucionMapper;

    // 1. Registrar una nueva devolución
    @Override
    public PedidoDevolucionDto guardar(PedidoDevolucionDto pedidoDevolucionDto) {

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionMapper.toEntity(pedidoDevolucionDto);

        pedidoDevolucion.setId_pedido_Devolucion(null);

        return pedidoDevolucionMapper.toDto(
                pedidoDevolucionRepository.save(pedidoDevolucion));
    }

    // 2. Listar todas las devoluciones
    @Override
    public List<PedidoDevolucionDto> listarTodos() {

        return pedidoDevolucionRepository.findAll()
                .stream()
                .map(pedidoDevolucionMapper::toDto)
                .toList();
    }

    // 3. Consultar devolución por ID
    @Override
    public PedidoDevolucionDto buscarPorId(Integer id) {

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        return pedidoDevolucionMapper.toDto(pedidoDevolucion);
    }

    // 4. Actualizar devolución
    @Override
    public PedidoDevolucionDto actualizar(Integer id, PedidoDevolucionDto pedidoDevolucionDto) {

        PedidoDevolucion pedidoDevolucionExistente = pedidoDevolucionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionMapper.toEntity(pedidoDevolucionDto);

        pedidoDevolucionExistente.setMotivoDevolucion(
                pedidoDevolucion.getMotivoDevolucion());

        return pedidoDevolucionMapper.toDto(
                pedidoDevolucionRepository.save(pedidoDevolucionExistente));
    }

    // 5. Eliminar devolución
    @Override
    public void eliminar(Integer id) {

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        pedidoDevolucionRepository.delete(pedidoDevolucion);
    }

    // 6. Procesar devolución
    @Override
    public PedidoDevolucionDto procesarDevolucion(Integer id) {

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        return pedidoDevolucionMapper.toDto(
                pedidoDevolucionRepository.save(pedidoDevolucion));
    }
}
