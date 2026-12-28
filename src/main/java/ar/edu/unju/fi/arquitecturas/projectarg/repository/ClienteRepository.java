package ar.edu.unju.fi.arquitecturas.projectarg.repository;

import ar.edu.unju.fi.arquitecturas.projectarg.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, UUID> {
    boolean existsByDocumento(String documento);
    Optional<Cliente> findByDocumento(String documento);
}

