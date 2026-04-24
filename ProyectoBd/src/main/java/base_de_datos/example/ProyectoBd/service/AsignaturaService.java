package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.Asignatura;
import base_de_datos.example.ProyectoBd.repository.AsignaturaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AsignaturaService {

    @Autowired
    private AsignaturaRepository repository;

    @PersistenceContext
    private EntityManager entityManager;

    public List<Asignatura> getAll() {
        return repository.findAll();
    }

    public Asignatura getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public void save(Asignatura asignatura) {
        if (asignatura.getId() == null || getById(asignatura.getId()) == null) {
            // Insertar usando SP_ING_ASIGNATURAS
            StoredProcedureQuery query = entityManager
                .createStoredProcedureQuery("SP_ING_ASIGNATURAS")
                .registerStoredProcedureParameter("ASIGNATURA", String.class, ParameterMode.IN)
                .registerStoredProcedureParameter("CREDITOS", Integer.class, ParameterMode.IN)
                .registerStoredProcedureParameter("CODIGO", String.class, ParameterMode.IN)
                .setParameter("ASIGNATURA", asignatura.getAsignatura())
                .setParameter("CREDITOS", asignatura.getCreditos())
                .setParameter("CODIGO", asignatura.getCodigo());
            query.execute();
        } else {
            // Actualizar usando SP_ACT_ASIGNATURAS
            StoredProcedureQuery query = entityManager
                .createStoredProcedureQuery("SP_ACT_ASIGNATURAS")
                .registerStoredProcedureParameter("COD", Long.class, ParameterMode.IN)
                .registerStoredProcedureParameter("ASIGNATURA", String.class, ParameterMode.IN)
                .registerStoredProcedureParameter("CREDITOS", Integer.class, ParameterMode.IN)
                .registerStoredProcedureParameter("CODIGO", String.class, ParameterMode.IN)
                .setParameter("COD", asignatura.getId())
                .setParameter("ASIGNATURA", asignatura.getAsignatura())
                .setParameter("CREDITOS", asignatura.getCreditos())
                .setParameter("CODIGO", asignatura.getCodigo());
            query.execute();
        }
    }

    @Transactional
    public void delete(Long id) {
        // Borrar usando SP_DEL_ASIGNATURAS
        StoredProcedureQuery query = entityManager
            .createStoredProcedureQuery("SP_DEL_ASIGNATURAS")
            .registerStoredProcedureParameter("COD", Long.class, ParameterMode.IN)
            .setParameter("COD", id);
        query.execute();
    }
}
