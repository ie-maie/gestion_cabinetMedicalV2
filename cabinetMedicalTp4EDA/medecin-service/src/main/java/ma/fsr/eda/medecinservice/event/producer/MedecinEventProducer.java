package ma.fsr.eda.medecinservice.event.producer;

import java.util.UUID;
import ma.fsr.eda.medecinservice.event.dto.MedecinCreatedEvent;
import ma.fsr.eda.medecinservice.model.Medecin;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MedecinEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishMedecinCreated(Medecin medecin) {
        MedecinCreatedEvent event = new MedecinCreatedEvent(
            UUID.randomUUID().toString(),
            medecin.getId(),
            medecin.getNom(),
            medecin.getSpecialite(),
            medecin.getEmail(),
            medecin.getDateCreation()
        );
        kafkaTemplate.send("medecin.created", medecin.getId(), event);
    }
}
