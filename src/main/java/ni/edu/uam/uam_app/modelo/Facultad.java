package ni.edu.uam.uam_app.modelo;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.math.BigDecimal;

@Entity
@Getter @Setter
public class Facultad {
    @Id
    private String codigo;

    @Column(name = "Nombre", length = 50, nullable = false)
    @Required(message = "El nombre de la facultad es obligatorio")
    private String nombre;

    @Column(name = "Costo", nullable = false, precision = 10, scale = 2)
    @Required(message = "El costo es obligatorio")
    private BigDecimal costo;

    @Column(name = "Jornada", length = 20, nullable = false)
    @Required(message = "La jornada es obligatoria")
    private String jornada;
}