package ma.fsr.eda.rendezvousservice.service;

import java.util.Comparator;
import java.util.List;
import ma.fsr.eda.rendezvousservice.event.producer.RendezVousEventProducer;
import ma.fsr.eda.rendezvousservice.model.RendezVous;
import ma.fsr.eda.rendezvousservice.repository.MedecinProjectionRepository;
import ma.fsr.eda.rendezvousservice.repository.PatientProjectionRepository;
import ma.fsr.eda.rendezvousservice.repository.RendezVousRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RendezVousService {

    private final RendezVousRepository repository;
    private final PatientProjectionRepository patientRepo;
    private final MedecinProjectionRepository medecinRepo;
    private final RendezVousEventProducer eventProducer;

    public List<RendezVous> getAll() {
        return repository.findAll();
    }

    public RendezVous getById(String id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Rendez-vous introuvable: " + id));
    }

    public List<RendezVous> getByPatientId(String patientId) {
        return repository.findByPatientId(patientId);
    }

    public List<RendezVous> getByMedecinId(String medecinId) {
        return repository.findByMedecinId(medecinId);
    }

    @Transactional
    public RendezVous create(RendezVous rdv) {
        if (!patientRepo.existsById(rdv.getPatientId())) {
            rdv.setStatus("REJECTED");
            eventProducer.publishRendezVousRejected(rdv, "Patient inexistant");
            throw new RuntimeException("Patient inexistant");
        }
        if (!medecinRepo.existsById(rdv.getMedecinId())) {
            rdv.setStatus("REJECTED");
            eventProducer.publishRendezVousRejected(rdv, "Medecin inexistant");
            throw new RuntimeException("Medecin inexistant");
        }
        rdv.setId(null);
        rdv.setStatus("CREATED");
        RendezVous saved = repository.save(rdv);
        eventProducer.publishRendezVousCreated(saved);
        return saved;
    }

    @Transactional
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Rendez-vous introuvable: " + id);
        }
        repository.deleteById(id);
    }

    @Transactional
    public RendezVous updateStatus(String id, String status) {
        RendezVous rdv = getById(id);
        rdv.setStatus(status);
        return repository.save(rdv);
    }

    @Transactional
    public void cancelLatestCreatedByConsultationFailure(String consultationId, String reason) {
        repository.findAll().stream()
            .filter(rdv -> "CREATED".equals(rdv.getStatus()))
            .max(Comparator.comparing(RendezVous::getDateRendezVous, Comparator.nullsLast(Comparator.naturalOrder())))
            .ifPresent(rdv -> {
                rdv.setStatus("CANCELLED");
                repository.save(rdv);
                eventProducer.publishRendezVousCancelled(rdv, "Facturation echouee: " + consultationId + " - " + reason);
            });
    }
}
