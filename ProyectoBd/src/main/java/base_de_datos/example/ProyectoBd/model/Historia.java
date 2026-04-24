package base_de_datos.example.ProyectoBd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "HISTORIAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(HistoriaId.class)
public class Historia {

    @Id
    @Column(name = "HIST_PERIODO", length = 6)
    private String periodo;

    @Id
    @Column(name = "TERC_ID")
    private Long terceroId;

    @Id
    @Column(name = "CURS_ID")
    private Long cursoId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TERC_ID", insertable = false, updatable = false)
    private Tercero tercero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CURS_ID", insertable = false, updatable = false)
    private Curso curso;

    @Column(name = "HIST_NOTA", precision = 2, scale = 1)
    private BigDecimal nota;
}
