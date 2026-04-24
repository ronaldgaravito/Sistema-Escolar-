package base_de_datos.example.ProyectoBd.repository;

import base_de_datos.example.ProyectoBd.model.Asignatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsignaturaRepository extends JpaRepository<Asignatura, Long> {
}
