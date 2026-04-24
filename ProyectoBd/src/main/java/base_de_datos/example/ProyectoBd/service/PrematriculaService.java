package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.Prematricula;
import base_de_datos.example.ProyectoBd.model.PrematriculaId;
import base_de_datos.example.ProyectoBd.repository.PrematriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrematriculaService {

    @Autowired
    private PrematriculaRepository repository;

    public List<Prematricula> getAll() {
        return repository.findAll();
    }

    public Prematricula getById(PrematriculaId id) {
        return repository.findById(id).orElse(null);
    }

    public void save(Prematricula prematricula) {
        repository.save(prematricula);
    }

    public void delete(PrematriculaId id) {
        repository.deleteById(id);
    }
}
