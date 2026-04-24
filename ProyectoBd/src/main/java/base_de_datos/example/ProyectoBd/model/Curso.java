package base_de_datos.example.ProyectoBd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CURSOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Curso {

    @Id
    @Column(name = "CURS_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TERC_ID")
    private Tercero tercero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ASIG_ID")
    private Asignatura asignatura;

    @Column(name = "CURS_PERIODO", length = 6)
    private String periodo;
}
