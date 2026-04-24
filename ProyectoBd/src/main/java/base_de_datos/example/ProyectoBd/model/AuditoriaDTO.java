package base_de_datos.example.ProyectoBd.model;

import java.util.Date;

public class AuditoriaDTO {
    private Date fecha;
    private String usuario;
    private Long terceroId;
    private String nombres;
    private String apellidos;
    private Long cursoId;
    private String asignatura;
    private Double notaAnt;
    private Double notaDesp;

    public AuditoriaDTO() {}

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public Long getTerceroId() { return terceroId; }
    public void setTerceroId(Long terceroId) { this.terceroId = terceroId; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    public Double getNotaAnt() { return notaAnt; }
    public void setNotaAnt(Double notaAnt) { this.notaAnt = notaAnt; }

    public Double getNotaDesp() { return notaDesp; }
    public void setNotaDesp(Double notaDesp) { this.notaDesp = notaDesp; }
}
