package base_de_datos.example.ProyectoBd.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PROGRAMAS")
public class Programa {

    @Id
    @Column(name = "PROG_ID")
    private Long id;

    @Column(name = "PROG_PROGRAMA", length = 50)
    private String programa;

    // Getters y Setters manuales (para evitar dependencias de Lombok)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }
}
