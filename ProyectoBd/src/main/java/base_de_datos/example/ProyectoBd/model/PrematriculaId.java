package base_de_datos.example.ProyectoBd.model;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrematriculaId implements Serializable {
    private String periodo;
    private Long terceroId;
    private Long asignaturaId;
}
