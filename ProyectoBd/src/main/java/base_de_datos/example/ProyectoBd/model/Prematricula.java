package base_de_datos.example.ProyectoBd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PREMATRICULAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(PrematriculaId.class)
public class Prematricula {

    @Id
    @Column(name = "PREM_PERIODO", length = 6)
    private String periodo;

    @Id
    @Column(name = "TERC_ID")
    private Long terceroId;

    @Id
    @Column(name = "ASIG_ID")
    private Long asignaturaId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TERC_ID", insertable = false, updatable = false)
    private Tercero tercero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ASIG_ID", insertable = false, updatable = false)
    private Asignatura asignatura;
}
