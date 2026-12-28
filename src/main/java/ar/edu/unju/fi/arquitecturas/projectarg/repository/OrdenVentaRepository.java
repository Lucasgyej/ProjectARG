package ar.edu.unju.fi.arquitecturas.projectarg.repository;

import ar.edu.unju.fi.arquitecturas.projectarg.model.OrdenVenta;
import ar.edu.unju.fi.arquitecturas.projectarg.model.enums.EstadoOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrdenVentaRepository extends JpaRepository<OrdenVenta, UUID> {
    Optional<OrdenVenta> findByNumeroComprobante(String numeroComprobante);
    List<OrdenVenta> findByEstado(EstadoOrden estado);
}
