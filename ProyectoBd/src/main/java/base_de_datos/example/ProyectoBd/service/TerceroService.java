package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.Tercero;
import base_de_datos.example.ProyectoBd.repository.TerceroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TerceroService {

    @Autowired
    private TerceroRepository repository;

    public List<Tercero> getAll() {
        return repository.findAll();
    }

    public Tercero getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void save(Tercero tercero) {
        repository.save(tercero);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Solo estudiantes (tipo = 'E'), ordenados por apellido
    public List<Tercero> getEstudiantes() {
        return repository.findByTipoOrderByApellidosAscNombresAsc(0);
    }

    // Profesores (tipo = 1), ordenados por apellido
    public List<Tercero> getProfesores() {
        return repository.findByTipoOrderByApellidosAscNombresAsc(1);
    }
}
