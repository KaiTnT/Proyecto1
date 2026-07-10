package com.luzyvida.paginaempresa;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MiembroRepository extends JpaRepository<Miembro, Long> {

    List<Miembro> findByNombreContainingIgnoreCase(String nombre);
}



