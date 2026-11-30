
package com.sena.skyheart.servicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.UsuarioDto;
import com.sena.skyheart.mappers.UsuarioMapper;
import com.sena.skyheart.models.usuario.Usuario;
import com.sena.skyheart.repository.UsuarioRepository;
import com.sena.skyheart.services.UsuarioService;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    // 1. Registrar un nuevo usuario
    @Override
    public UsuarioDto guardar(UsuarioDto usuarioDto) {

        Usuario usuario = usuarioMapper.toEntidad(usuarioDto);

        return usuarioMapper.toDto(
                usuarioRepository.save(usuario));
    }

    // 2. Registrar múltiples usuarios por lote
    @Override
    public List<UsuarioDto> guardarTodos(List<UsuarioDto> usuarioDtos) {

        List<Usuario> usuarios = usuarioDtos.stream()
                .map(usuarioMapper::toEntidad)
                .toList();

        return usuarioRepository.saveAll(usuarios)
                .stream()
                .map(usuarioMapper::toDto)
                .toList();
    }

    // 3. Listar todos los usuarios
    @Override
    public List<UsuarioDto> listarTodos() {

        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toDto)
                .toList();
    }

    // 4. Consultar usuario por ID
    @Override
    public UsuarioDto buscarPorId(long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario con ID: " + id));

        return usuarioMapper.toDto(usuario);
    }

    // 5. Actualizar usuario
    @Override
    public UsuarioDto actualizar(Long id, UsuarioDto usuarioDto) {

        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario con ID: " + id));

        Usuario usuario = usuarioMapper.toEntidad(usuarioDto);

        usuarioExistente.setNumIde(usuario.getNumIde());
        usuarioExistente.setNom(usuario.getNom());
        usuarioExistente.setApe(usuario.getApe());
        usuarioExistente.setCorr(usuario.getCorr());
        usuarioExistente.setDir(usuario.getDir());
        usuarioExistente.setFechaNac(usuario.getFechaNac());
        usuarioExistente.setTel(usuario.getTel());

        return usuarioMapper.toDto(
                usuarioRepository.save(usuarioExistente));
    }

    // 6. Eliminar usuario
    @Override
    public UsuarioDto eliminar(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario con ID: " + id));

        UsuarioDto usuarioDto = usuarioMapper.toDto(usuario);

        usuarioRepository.delete(usuario);

        return usuarioDto;
    }
}
