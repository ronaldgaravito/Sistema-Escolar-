package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.Curso;
import base_de_datos.example.ProyectoBd.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository repository;

    public List<Curso> getAll() {
        return repository.findAll();
    }

    public Curso getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void save(Curso curso) {
        repository.save(curso);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
