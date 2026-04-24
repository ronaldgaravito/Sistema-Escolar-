package base_de_datos.example.ProyectoBd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import base_de_datos.example.ProyectoBd.model.Programa;
import base_de_datos.example.ProyectoBd.repository.ProgramaRepository;

@Service
public class ProgramaService {

    @Autowired
    private ProgramaRepository repository;

    public List<Programa> getAll() {
        return repository.findAll();
    }

    public Programa getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void save(Programa programa) {
        repository.save(programa);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
