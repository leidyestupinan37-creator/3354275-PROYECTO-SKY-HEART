package com.sena.skyheart.repository;

import com.sena.skyheart.models.MetodoReembolso;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface MetodoReembolsoRepository extends JpaRepository<MetodoReembolso, Integer> {
    List<MetodoReembolso> findByActivoTrue();
}
