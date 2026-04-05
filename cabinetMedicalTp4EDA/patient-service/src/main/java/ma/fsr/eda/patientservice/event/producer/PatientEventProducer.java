package ma.fsr.eda.patientservice.event.producer;

import java.util.UUID;
import ma.fsr.eda.patientservice.event.dto.PatientCreatedEvent;
import ma.fsr.eda.patientservice.model.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PatientEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishPatientCreated(Patient patient) {
        PatientCreatedEvent event = new PatientCreatedEvent(
            UUID.randomUUID().toString(),
            patient.getId(),
            patient.getNom(),
            patient.getEmail(),
            patient.getDateCreation()
        );
        kafkaTemplate.send("patient.created", patient.getId(), event);
    }
}
