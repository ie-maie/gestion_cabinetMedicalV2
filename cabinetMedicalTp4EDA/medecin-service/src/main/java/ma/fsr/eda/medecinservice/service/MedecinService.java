package ma.fsr.eda.medecinservice.service;

import java.time.LocalDateTime;
import java.util.List;
import ma.fsr.eda.medecinservice.event.producer.MedecinEventProducer;
import ma.fsr.eda.medecinservice.model.Medecin;
import ma.fsr.eda.medecinservice.repository.MedecinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MedecinService {

    private final MedecinRepository repository;
    private final MedecinEventProducer eventProducer;

    public List<Medecin> getAll() {
        return repository.findAll();
    }

    public Medecin getById(String id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Medecin introuvable: " + id));
    }

    @Transactional
    public Medecin create(Medecin medecin) {
        medecin.setId(null);
        medecin.setDateCreation(LocalDateTime.now());
        Medecin saved = repository.save(medecin);
        eventProducer.publishMedecinCreated(saved);
        return saved;
    }

    @Transactional
    public Medecin update(String id, Medecin medecin) {
        Medecin existing = getById(id);
        existing.setNom(medecin.getNom());
        existing.setSpecialite(medecin.getSpecialite());
        existing.setEmail(medecin.getEmail());
        return repository.save(existing);
    }

    @Transactional
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Medecin introuvable: " + id);
        }
        repository.deleteById(id);
    }
}
