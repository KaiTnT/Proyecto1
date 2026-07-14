package com.luzyvida.paginaempresa;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FotoGaleriaRepository extends JpaRepository<FotoGaleria, Long> {
    List<FotoGaleria> findAllByOrderByFechaSubidaDesc();
}
