package base_de_datos.example.ProyectoBd.model;

import java.io.Serializable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TercPensumId implements Serializable {
    private Long pensumId;
    private Long terceroId;
    public TercPensumId(Long pensumId, Long terceroId) {
        this.pensumId = pensumId;
        this.terceroId = terceroId;
    }
}
