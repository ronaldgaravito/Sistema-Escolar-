package base_de_datos.example.ProyectoBd.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ASIGNATURAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asignatura {

    @Id
    @Column(name = "ASIG_ID")
    private Long id;

    @Column(name = "ASIG_ASIGNATURA", length = 50)
    private String asignatura;

    @Column(name = "ASIG_CREDITOS")
    private Integer creditos;

    @Column(name = "ASIG_CODIGO", length = 6)
    private String codigo;
}
