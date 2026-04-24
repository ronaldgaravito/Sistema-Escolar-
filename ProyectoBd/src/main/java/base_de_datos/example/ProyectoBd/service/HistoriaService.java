package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.Historia;
import base_de_datos.example.ProyectoBd.model.HistoriaId;
import base_de_datos.example.ProyectoBd.repository.HistoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoriaService {

    @Autowired
    private HistoriaRepository repository;

    public List<Historia> getAll() {
        return repository.findAll();
    }

    public Historia getById(HistoriaId id) {
        return repository.findById(id).orElse(null);
    }

    public void save(Historia historia) {
        repository.save(historia);
    }

    public void delete(HistoriaId id) {
        repository.deleteById(id);
    }
}
