package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.PensumAssignmentHistory;
import base_de_datos.example.ProyectoBd.repository.PensumAssignmentHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PensumAssignmentHistoryService {

  @Autowired
  private PensumAssignmentHistoryRepository repository;

  public void logAssignment(Long pensumId, Long terceroId, String periodo) {
     PensumAssignmentHistory h = new PensumAssignmentHistory();
     h.setPensumId(pensumId);
     h.setTerceroId(terceroId);
     h.setPeriodo(periodo);
     h.setFecha(LocalDateTime.now());
     repository.save(h);
  }

  public List<PensumAssignmentHistory> findAll() {
     return repository.findAll(Sort.by(Sort.Direction.DESC, "fecha"));
  }

  public List<PensumAssignmentHistory> findByTerceroId(Long id) {
     return repository.findByTerceroIdOrderByFechaDesc(id);
  }
}
