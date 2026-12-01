package com.sena.skyheart.servicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.TrazabilidadPedidoDto;
import com.sena.skyheart.mappers.TrazabilidadPedidoMapper;
import com.sena.skyheart.models.EstadoPedido;
import com.sena.skyheart.models.Pedido;
import com.sena.skyheart.models.TrazabilidadPedido;
import com.sena.skyheart.repository.EstadoPedidoRepository;
import com.sena.skyheart.repository.PedidoRepository;
import com.sena.skyheart.repository.TrazabilidadPedidoRepository;
import com.sena.skyheart.services.TrazabilidadPedidoService;

@Service
@RequiredArgsConstructor
public class TrazabilidadPedidoServiceImpl implements TrazabilidadPedidoService {

    private final TrazabilidadPedidoRepository trazabilidadPedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final EstadoPedidoRepository estadoPedidoRepository;
    private final TrazabilidadPedidoMapper trazabilidadPedidoMapper;

    @Override
    public List<TrazabilidadPedidoDto> listarTodos() {
        return trazabilidadPedidoRepository.findAll()
                .stream()
                .map(trazabilidadPedidoMapper::toDto)
                .toList();
    }

    @Override
    public List<TrazabilidadPedidoDto> buscarPorPedido(Integer idPedido) {
        // Ajusta el método del repositorio según el nombre del campo ID en tu entidad Pedido
        return trazabilidadPedidoRepository.findByPedido_IdPedido(idPedido)
                .stream()
                .map(trazabilidadPedidoMapper::toDto)
                .toList();
    }

    @Override
    public TrazabilidadPedidoDto buscarPorId(Integer id) {
        TrazabilidadPedido trazabilidad = trazabilidadPedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la trazabilidad de pedido con ID: " + id));

        return trazabilidadPedidoMapper.toDto(trazabilidad);
    }

    @Override
    public TrazabilidadPedidoDto guardar(TrazabilidadPedidoDto dto) {
        Pedido pedido = pedidoRepository.findById(dto.getIdPedido())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el pedido con ID: " + dto.getIdPedido()));

        EstadoPedido estadoPedido = estadoPedidoRepository.findById(dto.getIdEstadoPedido())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el estado de pedido con ID: " + dto.getIdEstadoPedido()));

        TrazabilidadPedido trazabilidad = trazabilidadPedidoMapper.toEntidad(dto);
        trazabilidad.setIdTraz(null);
        trazabilidad.setPedido(pedido);
        trazabilidad.setEstadoPedido(estadoPedido);

        return trazabilidadPedidoMapper.toDto(
                trazabilidadPedidoRepository.save(trazabilidad));
    }

    @Override
    public TrazabilidadPedidoDto actualizar(Integer id, TrazabilidadPedidoDto dto) {
        TrazabilidadPedido trazabilidadExistente = trazabilidadPedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la trazabilidad de pedido con ID: " + id));

        Pedido pedido = pedidoRepository.findById(dto.getIdPedido())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el pedido con ID: " + dto.getIdPedido()));

        EstadoPedido estadoPedido = estadoPedidoRepository.findById(dto.getIdEstadoPedido())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el estado de pedido con ID: " + dto.getIdEstadoPedido()));

        TrazabilidadPedido datosNuevos = trazabilidadPedidoMapper.toEntidad(dto);

        trazabilidadExistente.setFecCam(
                datosNuevos.getFecCam() != null
                        ? datosNuevos.getFecCam()
                        : trazabilidadExistente.getFecCam());
        trazabilidadExistente.setObser(datosNuevos.getObser());
        trazabilidadExistente.setUbiAc(datosNuevos.getUbiAc());
        trazabilidadExistente.setPedido(pedido);
        trazabilidadExistente.setEstadoPedido(estadoPedido);

        return trazabilidadPedidoMapper.toDto(
                trazabilidadPedidoRepository.save(trazabilidadExistente));
    }

    @Override
    public void eliminar(Integer id) {
        TrazabilidadPedido trazabilidad = trazabilidadPedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la trazabilidad de pedido con ID: " + id));

        trazabilidadPedidoRepository.delete(trazabilidad);
    }
}