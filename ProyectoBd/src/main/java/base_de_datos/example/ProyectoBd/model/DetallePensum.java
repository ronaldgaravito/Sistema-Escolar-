package base_de_datos.example.ProyectoBd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "DETALLE_PENSUMS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(DetallePensumId.class)
public class DetallePensum {

    @Id
    @Column(name = "PENS_ID")
    private Long pensumId;

    @Id
    @Column(name = "ASIG_ID")
    private Long asignaturaId;

    @Column(name = "DETAPE_NIVEL", length = 2)
    private String nivel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PENS_ID", insertable = false, updatable = false)
    private Pensum pensum;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ASIG_ID", insertable = false, updatable = false)
    private Asignatura asignatura;

    // Getters/setters explícitos
    public Long getPensumId() { return pensumId; }
    public void setPensumId(Long pensumId) { this.pensumId = pensumId; }
    public Long getAsignaturaId() { return asignaturaId; }
    public void setAsignaturaId(Long asignaturaId) { this.asignaturaId = asignaturaId; }
    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }
    public Pensum getPensum() { return pensum; }
    public void setPensum(Pensum pensum) { this.pensum = pensum; }
    public Asignatura getAsignatura() { return asignatura; }
    public void setAsignatura(Asignatura asignatura) { this.asignatura = asignatura; }
}
