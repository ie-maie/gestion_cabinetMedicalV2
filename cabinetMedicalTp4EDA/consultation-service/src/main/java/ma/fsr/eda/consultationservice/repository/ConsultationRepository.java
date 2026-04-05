package ma.fsr.eda.consultationservice.repository;

import java.util.List;
import ma.fsr.eda.consultationservice.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation, String> {
    List<Consultation> findByRendezVousId(String rendezVousId);
}
