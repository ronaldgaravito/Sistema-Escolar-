package base_de_datos.example.ProyectoBd.repository;

import base_de_datos.example.ProyectoBd.model.TercPensum;
import base_de_datos.example.ProyectoBd.model.TercPensumId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TercPensumRepository extends JpaRepository<TercPensum, TercPensumId> {
}
