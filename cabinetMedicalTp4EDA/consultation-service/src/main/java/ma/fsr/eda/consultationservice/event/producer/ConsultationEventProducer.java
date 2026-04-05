package ma.fsr.eda.consultationservice.event.producer;

import java.time.LocalDateTime;
import java.util.UUID;
import ma.fsr.eda.consultationservice.event.dto.ConsultationCreatedEvent;
import ma.fsr.eda.consultationservice.event.dto.ConsultationRejectedEvent;
import ma.fsr.eda.consultationservice.model.Consultation;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConsultationEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishConsultationCreated(Consultation consultation) {
        ConsultationCreatedEvent event = new ConsultationCreatedEvent(
            UUID.randomUUID().toString(),
            consultation.getId(),
            consultation.getRendezVousId(),
            consultation.getPatientId(),
            consultation.getMedecinId(),
            consultation.getDateConsultation(),
            consultation.getStatut()
        );
        kafkaTemplate.send("consultation.created", consultation.getId(), event);
    }

    public void publishConsultationRejected(String rendezVousId, String reason) {
        ConsultationRejectedEvent event = new ConsultationRejectedEvent(
            UUID.randomUUID().toString(),
            rendezVousId,
            reason,
            LocalDateTime.now()
        );
        kafkaTemplate.send("consultation.rejected", rendezVousId, event);
    }
}
