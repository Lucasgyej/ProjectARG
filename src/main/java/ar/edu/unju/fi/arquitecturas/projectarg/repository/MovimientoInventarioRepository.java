package ar.edu.unju.fi.arquitecturas.projectarg.repository;

import ar.edu.unju.fi.arquitecturas.projectarg.model.MovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, UUID> {
    List<MovimientoInventario> findByProductoIdOrderByFechaMovimientoDesc(UUID productoId);
}

