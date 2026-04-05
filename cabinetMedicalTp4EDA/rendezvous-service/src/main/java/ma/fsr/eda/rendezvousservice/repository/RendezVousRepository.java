package ma.fsr.eda.rendezvousservice.repository;

import java.util.List;
import ma.fsr.eda.rendezvousservice.model.RendezVous;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RendezVousRepository extends JpaRepository<RendezVous, String> {
    List<RendezVous> findByPatientId(String patientId);
    List<RendezVous> findByMedecinId(String medecinId);
}
