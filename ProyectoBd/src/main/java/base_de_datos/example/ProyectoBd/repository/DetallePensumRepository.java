package base_de_datos.example.ProyectoBd.repository;

import base_de_datos.example.ProyectoBd.model.DetallePensum;
import base_de_datos.example.ProyectoBd.model.DetallePensumId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetallePensumRepository extends JpaRepository<DetallePensum, DetallePensumId> {
    List<DetallePensum> findByPensumId(Long pensumId);
}
