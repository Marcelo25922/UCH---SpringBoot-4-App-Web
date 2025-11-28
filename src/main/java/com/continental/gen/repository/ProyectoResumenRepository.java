package com.continental.gen.repository;

import com.continental.gen.model.ProyectoResumen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProyectoResumenRepository extends JpaRepository<ProyectoResumen, Long> {
    List<ProyectoResumen> findAllByOrderByFechaCreacionDesc();
}
