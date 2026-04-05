package ma.fsr.eda.consultationservice.service;

import java.time.LocalDateTime;
import java.util.List;
import ma.fsr.eda.consultationservice.event.dto.RendezVousCreatedEvent;
import ma.fsr.eda.consultationservice.event.producer.ConsultationEventProducer;
import ma.fsr.eda.consultationservice.model.Consultation;
import ma.fsr.eda.consultationservice.repository.ConsultationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final ConsultationRepository repository;
    private final ConsultationEventProducer eventProducer;

    @Transactional
    public void createConsultationFromRdv(RendezVousCreatedEvent event) {
        try {
            Consultation consultation = new Consultation();
            consultation.setRendezVousId(event.getRendezVousId());
            consultation.setPatientId(event.getPatientId());
            consultation.setMedecinId(event.getMedecinId());
            consultation.setDateConsultation(LocalDateTime.now());
            consultation.setStatut("CREATED");
            Consultation saved = repository.save(consultation);
            eventProducer.publishConsultationCreated(saved);
        } catch (Exception ex) {
            eventProducer.publishConsultationRejected(event.getRendezVousId(), "Erreur creation consultation");
        }
    }

    public List<Consultation> getAll() {
        return repository.findAll();
    }

    public Consultation getById(String id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Consultation introuvable: " + id));
    }

    public List<Consultation> getByRendezVousId(String rendezVousId) {
        return repository.findByRendezVousId(rendezVousId);
    }
}
