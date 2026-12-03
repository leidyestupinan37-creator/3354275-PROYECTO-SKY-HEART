
package com.sena.skyheart.servicesImpl.usuarios;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.usuarios.UsuarioDto;
import com.sena.skyheart.exceptions.RecursoDuplicadoException;
import com.sena.skyheart.mappers.usuarios.UsuarioMapper;
import com.sena.skyheart.models.usuarios.Usuario;
import com.sena.skyheart.repository.usuarios.UsuarioRepository;
import com.sena.skyheart.services.usuarios.UsuarioService;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    // 1. Registrar un nuevo usuario
    @Override
    public UsuarioDto guardar(UsuarioDto usuarioDto) {

        // Validar si el correo ya existe
        if (usuarioRepository.existsByCorr(usuarioDto.getCorre())) {
            throw new RecursoDuplicadoException(
                    "Ya existe un usuario registrado con ese correo");
        }

        // Validar si el número de identificación ya existe
        if (usuarioRepository.existsByNumIde(usuarioDto.getNumIden())) {
            throw new RecursoDuplicadoException(
                    "Ya existe un usuario registrado con ese número de identificación");
        }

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

        // Validar si otro usuario tiene ese correo
        if (usuarioRepository.existsByCorrAndIdNot(
                usuarioDto.getCorre(), id)) {

            throw new RecursoDuplicadoException(
                    "El correo ya está registrado por otro usuario");
        }

        // Validar si otro usuario tiene ese número de identificación
        if (usuarioRepository.existsByNumIdeAndIdNot(
                usuarioDto.getNumIden(), id)) {

            throw new RecursoDuplicadoException(
                    "El número de identificación ya está registrado por otro usuario");
        }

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
