package base_de_datos.example.ProyectoBd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TERC_PENSUMS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(TercPensumId.class)
public class TercPensum {

    @Id
    @Column(name = "PENS_ID")
    private Long pensumId;

    @Id
    @Column(name = "TERC_ID")
    private Long terceroId;

    @Column(name = "TEPE_PERIODO", length = 6)
    private String periodo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PENS_ID", insertable = false, updatable = false)
    private Pensum pensum;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TERC_ID", insertable = false, updatable = false)
    private Tercero tercero;

    // Explicit setters/getters to avoid Lombok dependency issues
    public void setTerceroId(Long id) { this.terceroId = id; }
    public void setPensumId(Long id) { this.pensumId = id; }
    public void setPeriodo(String p) { this.periodo = p; }
    public Long getTerceroId() { return this.terceroId; }
    public Long getPensumId() { return this.pensumId; }
    public String getPeriodo() { return this.periodo; }
}
