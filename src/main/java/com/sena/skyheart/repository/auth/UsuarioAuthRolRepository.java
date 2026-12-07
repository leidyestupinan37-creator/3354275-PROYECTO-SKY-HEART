
package com.sena.skyheart.repository.auth;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.skyheart.models.auth.UsuarioAuthRol;
import com.sena.skyheart.models.auth.UsuarioAuthRolId;

public interface UsuarioAuthRolRepository extends JpaRepository<UsuarioAuthRol, UsuarioAuthRolId> {

    List<UsuarioAuthRol> findByUsuarioAuth_IdAndActivoTrue(Long usuarioAuthId);

    List<UsuarioAuthRol> findByRol_NombreAndActivoTrue(String nombreRol);
}
