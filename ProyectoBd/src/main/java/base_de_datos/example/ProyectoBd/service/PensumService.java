package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.Pensum;
import base_de_datos.example.ProyectoBd.repository.PensumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PensumService {

    @Autowired
    private PensumRepository repository;

    public List<Pensum> getAll() {
        return repository.findAll();
    }

    public Pensum getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Pensum> getByProgramaId(Long programaId) {
        return repository.findByProgramaId(programaId);
    }

    public void save(Pensum pensum) {
        repository.save(pensum);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
