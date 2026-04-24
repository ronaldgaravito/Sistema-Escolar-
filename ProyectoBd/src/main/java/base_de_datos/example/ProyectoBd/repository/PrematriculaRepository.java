package base_de_datos.example.ProyectoBd.repository;

import base_de_datos.example.ProyectoBd.model.Prematricula;
import base_de_datos.example.ProyectoBd.model.PrematriculaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrematriculaRepository extends JpaRepository<Prematricula, PrematriculaId> {
}
