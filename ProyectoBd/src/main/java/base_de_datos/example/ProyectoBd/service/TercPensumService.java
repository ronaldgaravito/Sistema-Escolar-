package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.TercPensum;
import base_de_datos.example.ProyectoBd.model.TercPensumId;
import base_de_datos.example.ProyectoBd.repository.TercPensumRepository;
import base_de_datos.example.ProyectoBd.repository.HistoriaRepository;
import base_de_datos.example.ProyectoBd.model.Historia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TercPensumService {

    @Autowired
    private TercPensumRepository repository;

    @Autowired
    private HistoriaRepository historiaRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public List<TercPensum> getAll() {
        return repository.findAll();
    }

    @Transactional
    public void save(TercPensum tp) {
        // En lugar de repository.save(tp), hacemos un CALL al procedimiento almacenado
        StoredProcedureQuery query = entityManager
            .createStoredProcedureQuery("SP_ING_TERC_PENSUMS")
            .registerStoredProcedureParameter("T_ID", Long.class, ParameterMode.IN)
            .registerStoredProcedureParameter("P_ID", Long.class, ParameterMode.IN)
            .setParameter("T_ID", tp.getTerceroId())
            .setParameter("P_ID", tp.getPensumId());
        query.execute();
    }

    public void delete(TercPensumId id) {
        repository.deleteById(id);
    }

    public List<Historia> getAllHistorias() {
        return historiaRepository.findAll();
    }
}
