package ma.fsr.eda.patientservice.service;

import java.time.LocalDateTime;
import java.util.List;
import ma.fsr.eda.patientservice.event.producer.PatientEventProducer;
import ma.fsr.eda.patientservice.model.Patient;
import ma.fsr.eda.patientservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository repository;
    private final PatientEventProducer eventProducer;

    public List<Patient> getAll() {
        return repository.findAll();
    }

    public Patient getById(String id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Patient introuvable: " + id));
    }

    @Transactional
    public Patient create(Patient patient) {
        patient.setId(null);
        patient.setDateCreation(LocalDateTime.now());
        Patient saved = repository.save(patient);
        eventProducer.publishPatientCreated(saved);
        return saved;
    }

    @Transactional
    public Patient update(String id, Patient patient) {
        Patient existing = getById(id);
        existing.setNom(patient.getNom());
        existing.setEmail(patient.getEmail());
        existing.setTelephone(patient.getTelephone());
        return repository.save(existing);
    }

    @Transactional
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Patient introuvable: " + id);
        }
        repository.deleteById(id);
    }
}
