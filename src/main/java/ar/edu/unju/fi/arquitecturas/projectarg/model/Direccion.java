package ar.edu.unju.fi.arquitecturas.projectarg.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Embeddable
public class Direccion {
    private String calle;
    private String numero;
    private String ciudad;
    private String codigoPostal;
}