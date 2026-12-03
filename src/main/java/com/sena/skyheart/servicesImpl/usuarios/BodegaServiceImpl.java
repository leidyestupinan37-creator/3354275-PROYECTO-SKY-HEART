
package com.sena.skyheart.servicesImpl.usuarios;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.skyheart.dtos.usuarios.BodegaDto;
import com.sena.skyheart.mappers.usuarios.BodegaMapper;
import com.sena.skyheart.models.usuarios.Bodega;
import com.sena.skyheart.repository.usuarios.BodegaRepository;
import com.sena.skyheart.services.usuarios.BodegaService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BodegaServiceImpl implements BodegaService {

    private final BodegaRepository bodegaRepository;
    private final BodegaMapper bodegaMapper;

    // 1. Guardar bodega
    @Override
    public BodegaDto guardar(BodegaDto bodegaDto) {

        Bodega bodega = bodegaMapper.toEntidad(bodegaDto);

        bodega.setId(null);

        Bodega bodegaGuardada = bodegaRepository.save(bodega);

        return bodegaMapper.toDto(bodegaGuardada);
    }

    // 2. Listar todas las bodegas
    @Override
    public List<BodegaDto> listarTodos() {

        return bodegaRepository.findAll()
                .stream()
                .map(bodegaMapper::toDto)
                .toList();
    }

    // 3. Consultar bodega por ID
    @Override
    public BodegaDto buscarPorId(Long id) {

        Bodega bodega = bodegaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Bodega no encontrada: " + id));

        return bodegaMapper.toDto(bodega);
    }

    // 4. Actualizar bodega
    @Override
    public BodegaDto actualizar(Long id, BodegaDto bodegaDto) {

        Bodega bodegaExistente = bodegaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encuentra bodega con ID: " + id));

        bodegaExistente.setNumIde(bodegaDto.getNumIden());
        bodegaExistente.setNom(bodegaDto.getNomb());
        bodegaExistente.setApe(bodegaDto.getApell());
        bodegaExistente.setCorr(bodegaDto.getCorre());
        bodegaExistente.setDir(bodegaDto.getDirec());
        bodegaExistente.setFechaNac(bodegaDto.getFechaNaci());
        bodegaExistente.setTel(bodegaDto.getTele());

        Bodega bodegaActualizada = bodegaRepository.save(bodegaExistente);

        return bodegaMapper.toDto(bodegaActualizada);
    }

    // 5. Eliminar bodega
    @Override
    public void eliminar(Long id) {

        Bodega bodegaExistente = bodegaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encuentra bodega con ID: " + id));

        bodegaRepository.delete(bodegaExistente);
    }
}
