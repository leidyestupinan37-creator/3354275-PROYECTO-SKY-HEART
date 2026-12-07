package com.sena.skyheart.repository.auth;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.auth.UsuarioAuth;

public interface UsuarioAuthRepository extends JpaRepository<UsuarioAuth, Long> {

    Optional<UsuarioAuth> findByUser(String user);

    boolean existsByUser(String user);

    boolean existsByUsuario_Id(Long usuarioId);
}