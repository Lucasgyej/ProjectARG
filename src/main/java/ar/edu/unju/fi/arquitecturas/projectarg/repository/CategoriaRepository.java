package ar.edu.unju.fi.arquitecturas.projectarg.repository;

import ar.edu.unju.fi.arquitecturas.projectarg.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, UUID> {
    boolean existsByNombreIgnoreCase(String nombre);
}
