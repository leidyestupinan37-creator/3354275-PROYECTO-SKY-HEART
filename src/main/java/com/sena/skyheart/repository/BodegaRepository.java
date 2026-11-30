package com.sena.skyheart.repository;

import com.sena.skyheart.models.usuario.Bodega;


package com.sena.skyheart.repository;

import com.sena.skyheart.models.usuario.Bodega;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BodegaRepository extends JpaRepository<Bodega, Long> {

