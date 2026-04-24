package base_de_datos.example.ProyectoBd.model;

import jakarta.persistence.*;

@Entity
@Table(name = "PENSUMS")
public class Pensum {

    @Id
    @Column(name = "PENS_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PROG_ID")
    private Programa programa;

    @Column(name = "PENS_PERIODO", length = 6)
    private String periodo;
    // Getters / Setters (sin Lombok)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Programa getPrograma() { return programa; }
    public void setPrograma(Programa programa) { this.programa = programa; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
}
