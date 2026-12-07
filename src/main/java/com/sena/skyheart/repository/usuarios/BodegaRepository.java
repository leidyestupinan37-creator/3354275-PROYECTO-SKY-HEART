
package com.sena.skyheart.repository.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.skyheart.models.usuarios.Bodega;

@Repository
public interface BodegaRepository extends JpaRepository<Bodega, Long> {

}
