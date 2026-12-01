package com.sena.skyheart.servicesImpl;

import com.sena.skyheart.dtos.ClienteDto;
import com.sena.skyheart.mappers.ClienteMapper;
import com.sena.skyheart.models.usuario.Cliente;
import com.sena.skyheart.repository.ClienteRepository;
import com.sena.skyheart.services.ClienteService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Override
    @Transactional
    public ClienteDto guardar(ClienteDto dto) {
        Cliente cliente = clienteMapper.toEntidad(dto);
        cliente.setId(null);
        cliente.setApe(dto.getApell());
        cliente.setTipoCliente(dto.getTipoClienteId());
        cliente.setBarrio(dto.getBarrio());

        Cliente guardado = clienteRepository.save(cliente);
        return clienteMapper.toDto(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteDto> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(clienteMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteDto buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el cliente con ID: " + id));

        return clienteMapper.toDto(cliente);
    }

    @Override
    @Transactional
    public ClienteDto actualizar(Long id, ClienteDto dto) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el cliente con ID: " + id));

        existente.setNumIde(dto.getNumIden());
        existente.setNom(dto.getNomb());
        existente.setApe(dto.getApell());
        existente.setCorr(dto.getCorre());
        existente.setDir(dto.getDirec());
        existente.setFechaNac(dto.getFechaNaci());
        existente.setTel(dto.getTele());
        existente.setTipoCliente(dto.getTipoClienteId());
        existente.setBarrio(dto.getBarrio());

        Cliente actualizado = clienteRepository.save(existente);
        return clienteMapper.toDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el cliente con ID: " + id));

        clienteRepository.delete(cliente);
    }
}