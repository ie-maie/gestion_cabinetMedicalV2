package ma.fsr.eda.rendezvousservice.event.consumer;

import ma.fsr.eda.rendezvousservice.event.dto.PatientCreatedEvent;
import ma.fsr.eda.rendezvousservice.model.projection.PatientProjection;
import ma.fsr.eda.rendezvousservice.repository.PatientProjectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PatientEventConsumer {

    private final PatientProjectionRepository repository;

    @KafkaListener(
        topics = "patient.created",
        groupId = "rendezvous-group",
        properties = {"spring.json.value.default.type=ma.fsr.eda.rendezvousservice.event.dto.PatientCreatedEvent"}
    )
    public void consume(PatientCreatedEvent event) {
        PatientProjection projection = new PatientProjection();
        projection.setPatientId(event.getPatientId());
        projection.setNom(event.getNom());
        projection.setEmail(event.getEmail());
        repository.save(projection);
    }
}
