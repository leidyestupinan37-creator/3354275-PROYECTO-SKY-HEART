
package com.sena.skyheart.servicesImpl.pedidios;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.pedidos.EstadoPedidoDto;
import com.sena.skyheart.mappers.pedidos.EstadoPedidoMapper;
import com.sena.skyheart.models.pedidos.EstadoPedido;
import com.sena.skyheart.repository.pedidos.EstadoPedidoRepository;
import com.sena.skyheart.services.pedidos.EstadoPedidoService;

@Service
@RequiredArgsConstructor
public class EstadoPedidoServiceImpl implements EstadoPedidoService {

    private final EstadoPedidoRepository estadoPedidoRepository;
    private final EstadoPedidoMapper estadoPedidoMapper;

    // 1. Registrar un nuevo estado de pedido
    @Override
    public EstadoPedidoDto guardar(EstadoPedidoDto estadoPedidoDto) {

        EstadoPedido estadoPedido = estadoPedidoMapper.toEntidad(estadoPedidoDto);

        estadoPedido.setId_EstaPe(null);

        return estadoPedidoMapper.toDto(
                estadoPedidoRepository.save(estadoPedido));
    }

    // 2. Listar todos los estados de pedido
    @Override
    public List<EstadoPedidoDto> listarTodos() {

        return estadoPedidoRepository.findAll()
                .stream()
                .map(estadoPedidoMapper::toDto)
                .toList();
    }

    // 3. Consultar estado de pedido por ID
    @Override
    public EstadoPedidoDto buscarPorId(Long id) {

        Integer idEstado = id.intValue();

        EstadoPedido estadoPedido = estadoPedidoRepository.findById(idEstado)
                .orElseThrow(() -> new EntityNotFoundException(

                        "No se encontró el estado de pedido con ID: " + id));

        return estadoPedidoMapper.toDto(estadoPedido);
    }

    // 4. Actualizar estado de pedido
    @Override
    public EstadoPedidoDto actualizar(Long id, EstadoPedidoDto estadoPedidoDto) {

        Integer idEstado = id.intValue();

        EstadoPedido estadoExistente = estadoPedidoRepository.findById(idEstado)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el estado de pedido con ID: " + id));

        EstadoPedido estadoPedido = estadoPedidoMapper.toEntidad(estadoPedidoDto);

        estadoExistente.setNombre(estadoPedido.getNombre());

        return estadoPedidoMapper.toDto(
                estadoPedidoRepository.save(estadoExistente));
    }

    // 5. Eliminar estado de pedido
    @Override
    public void eliminar(Long id) {

        Integer idEstado = id.intValue();

        EstadoPedido estadoPedido = estadoPedidoRepository.findById(idEstado)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el estado de pedido con ID: " + id));

        estadoPedidoRepository.delete(estadoPedido);
    }
}
