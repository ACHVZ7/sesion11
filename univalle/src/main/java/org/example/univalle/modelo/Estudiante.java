package org.example.univalle.modelo;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.Required;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import java.time.LocalDate;


@Entity
@Getter
@Setter
public class Estudiante {

    @Id
    @Hidden
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    private String idEstudiante;

    @Column(name = "nombres_estudiante", length = 30, nullable = false)
    @Required(message = "el nombre no puede estar vacio")
    private String nombres;

    @Column(name = "apellidos_estudiante", length = 30, nullable = false)
    @Required(message = "el apellido no puede estar vacio")
    private String apellidos;

    @Column(name = "fecha_nac", nullable = false)
    @Required(message = "la fecha de nacimiento no puede estar vacia")
    private LocalDate fechaNac;

    @ManyToOne
    @JoinColumn(name = "idcarrera")
    @Required(message = " seleccione una carrera")
    private Carrera id_carrera;

    @Column(nullable = false)
    @Min(value = 0, message = "promedio debe ser mayor o igual a 0")
    @Max(value = 100, message = " promedio debe ser menor o igual a 100")
    private int promedio;

}
