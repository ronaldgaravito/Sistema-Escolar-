package base_de_datos.example.ProyectoBd.repository;

import base_de_datos.example.ProyectoBd.model.PensumAssignmentHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PensumAssignmentHistoryRepository extends JpaRepository<PensumAssignmentHistory, Long> {
  List<PensumAssignmentHistory> findByTerceroIdOrderByFechaDesc(Long terceroId);
  List<PensumAssignmentHistory> findAllByOrderByFechaDesc();
}
