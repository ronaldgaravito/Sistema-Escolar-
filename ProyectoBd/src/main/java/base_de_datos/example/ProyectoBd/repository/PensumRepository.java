package base_de_datos.example.ProyectoBd.repository;

import base_de_datos.example.ProyectoBd.model.Pensum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PensumRepository extends JpaRepository<Pensum, Long> {

    @Query("SELECT p FROM Pensum p WHERE p.programa.id = :programaId")
    List<Pensum> findByProgramaId(@Param("programaId") Long programaId);
}
