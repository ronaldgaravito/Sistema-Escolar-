package base_de_datos.example.ProyectoBd.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PENSUMS_HISTORIES")
public class PensumAssignmentHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "HIST_ID")
    private Long id;

    @Column(name = "PENS_ID")
    private Long pensumId;

    @Column(name = "TERC_ID")
    private Long terceroId;

    @Column(name = "HIST_FECHA")
    private LocalDateTime fecha;

    @Column(name = "HIST_PERIODO", length = 6)
    private String periodo;

    // Getters y setters (sin Lombok) para evitar dependencias de annotation processing
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPensumId() {
        return pensumId;
    }

    public void setPensumId(Long pensumId) {
        this.pensumId = pensumId;
    }

    public Long getTerceroId() {
        return terceroId;
    }

    public void setTerceroId(Long terceroId) {
        this.terceroId = terceroId;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
}
