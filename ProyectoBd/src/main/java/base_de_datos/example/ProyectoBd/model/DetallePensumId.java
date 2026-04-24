package base_de_datos.example.ProyectoBd.model;

import java.io.Serializable;

public class DetallePensumId implements Serializable {
    private Long pensumId;
    private Long asignaturaId;

    public DetallePensumId() {}

    public DetallePensumId(Long pensumId, Long asignaturaId) {
        this.pensumId = pensumId;
        this.asignaturaId = asignaturaId;
    }

    public Long getPensumId() { return pensumId; }
    public void setPensumId(Long pensumId) { this.pensumId = pensumId; }
    public Long getAsignaturaId() { return asignaturaId; }
    public void setAsignaturaId(Long asignaturaId) { this.asignaturaId = asignaturaId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DetallePensumId that = (DetallePensumId) o;
        return pensumId.equals(that.pensumId) && asignaturaId.equals(that.asignaturaId);
    }

    @Override
    public int hashCode() {
        return 31 * pensumId.hashCode() + asignaturaId.hashCode();
    }
}
