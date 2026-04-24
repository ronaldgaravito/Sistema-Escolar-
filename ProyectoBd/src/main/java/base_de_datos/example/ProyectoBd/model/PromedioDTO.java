package base_de_datos.example.ProyectoBd.model;

public class PromedioDTO {
    private Long terceroId;
    private String nombres;
    private String apellidos;
    private Double promedio;

    public PromedioDTO() {}

    public Long getTerceroId() { return terceroId; }
    public void setTerceroId(Long terceroId) { this.terceroId = terceroId; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public Double getPromedio() { return promedio; }
    public void setPromedio(Double promedio) { this.promedio = promedio; }
}
