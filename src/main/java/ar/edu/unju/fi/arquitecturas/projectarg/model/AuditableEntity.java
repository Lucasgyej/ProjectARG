package ar.edu.unju.fi.arquitecturas.projectarg.model;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass // no crees una tabla auditableentity en mysql en su lugar
                  // hereda esta columna en la tabla de cada clase hija
@EntityListeners(AuditingEntityListener.class) // esto mas el enable de config hace que spring escuche
                                               // automatic cuando ejecutes un save() -> create o lastmodified
public abstract class AuditableEntity {

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
