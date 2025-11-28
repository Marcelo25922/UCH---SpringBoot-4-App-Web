package com.continental.gen.repository;

import com.continental.gen.model.AscensorDetallado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AscensorDetalladoRepository extends JpaRepository<AscensorDetallado, Integer> {
}
