package ar.edu.unju.fi.arquitecturas.projectarg.repository;

import ar.edu.unju.fi.arquitecturas.projectarg.model.Proveedor;
import ar.edu.unju.fi.arquitecturas.projectarg.model.enums.EstadoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, UUID> {
    boolean existsByCuit(String cuit);
    List<Proveedor> findByEstado(EstadoEntidad estado);
}
