package ni.edu.uam.uam_app.modelo;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.LocalDate;

@Entity
@Getter @Setter
public class Alumno {
    @Id
    private String cif;

    @Column(name = "Nombres", length = 30, nullable = false)
    @Required(message = "El nombre es obligatorio")
    private String nombres;

    @Column(name = "Apellidos", length = 30, nullable = false)
    @Required(message = "El apellido es obligatorio")
    private String apellidos;

    private LocalDate fechaNacimiento;

    @Column(name = "Facultad", length = 30, nullable = false)
    @Required(message = "La carrera es obligatoria")
    private String Carrera;


}