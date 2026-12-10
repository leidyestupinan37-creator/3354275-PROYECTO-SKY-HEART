
package com.sena.skyheart.repository.auth;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.skyheart.models.auth.CodigoRecuperacion;

@Repository
public interface CodigoRecuperacionRepository
        extends JpaRepository<CodigoRecuperacion, Long> {

    Optional<CodigoRecuperacion> findTopByUsuarioAuth_IdOrderByFechaCreacionDesc(Long usuarioAuthId);

    void deleteByUsuarioAuth_Id(Long usuarioAuthId);
}
