package base_de_datos.example.ProyectoBd.repository;

import base_de_datos.example.ProyectoBd.model.Tercero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TerceroRepository extends JpaRepository<Tercero, Long> {

    // Filtra por tipo: 'E' = Estudiante, 'P' = Profesor, 'A' = Administrativo
    List<Tercero> findByTipoOrderByApellidosAscNombresAsc(Integer tipo);
}
