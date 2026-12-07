package com.sena.skyheart.repository.usuarios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.usuarios.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Buscar usuario por correo para autenticación / seguridad
    Optional<Usuario> findByCorrIgnoreCase(String corr);

    // Verificar si ya existe un usuario con ese correo
    boolean existsByCorr(String corr);

    // Verificar si ya existe un usuario con ese número de identificación
    boolean existsByNumIde(String numIde);

    // Verificar si otro usuario tiene ese correo
    boolean existsByCorrAndIdNot(String corr, Long id);

    // Verificar si otro usuario tiene ese número de identificación
    boolean existsByNumIdeAndIdNot(String numIde, Long id);
}