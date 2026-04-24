package base_de_datos.example.ProyectoBd.repository;

import base_de_datos.example.ProyectoBd.model.Historia;
import base_de_datos.example.ProyectoBd.model.HistoriaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoriaRepository extends JpaRepository<Historia, HistoriaId> {
}
