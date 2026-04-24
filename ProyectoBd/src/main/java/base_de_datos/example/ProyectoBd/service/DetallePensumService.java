package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.DetallePensum;
import base_de_datos.example.ProyectoBd.repository.DetallePensumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallePensumService {

    @Autowired
    private DetallePensumRepository repository;

    public List<DetallePensum> getByPensumId(Long pensumId) {
        return repository.findByPensumId(pensumId);
    }

    public void save(DetallePensum detalle) {
        repository.save(detalle);
    }

    public void delete(DetallePensum detalle) {
        repository.delete(detalle);
    }
}
