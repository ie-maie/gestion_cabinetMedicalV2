package ma.fsr.eda.rendezvousservice.event.producer;

import java.time.LocalDateTime;
import java.util.UUID;
import ma.fsr.eda.rendezvousservice.event.dto.RendezVousCancelledEvent;
import ma.fsr.eda.rendezvousservice.event.dto.RendezVousCreatedEvent;
import ma.fsr.eda.rendezvousservice.event.dto.RendezVousRejectedEvent;
import ma.fsr.eda.rendezvousservice.model.RendezVous;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RendezVousEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishRendezVousCreated(RendezVous rdv) {
        RendezVousCreatedEvent event = new RendezVousCreatedEvent(
            UUID.randomUUID().toString(),
            rdv.getId(),
            rdv.getPatientId(),
            rdv.getMedecinId(),
            rdv.getDateRendezVous(),
            rdv.getStatus()
        );
        kafkaTemplate.send("rendezvous.created", rdv.getId(), event);
    }

    public void publishRendezVousRejected(RendezVous rdv, String reason) {
        RendezVousRejectedEvent event = new RendezVousRejectedEvent(
            UUID.randomUUID().toString(),
            rdv.getPatientId(),
            rdv.getMedecinId(),
            rdv.getDateRendezVous(),
            reason
        );
        kafkaTemplate.send("rendezvous.rejected", UUID.randomUUID().toString(), event);
    }

    public void publishRendezVousCancelled(RendezVous rdv, String reason) {
        RendezVousCancelledEvent event = new RendezVousCancelledEvent(
            UUID.randomUUID().toString(),
            rdv.getId(),
            reason,
            LocalDateTime.now()
        );
        kafkaTemplate.send("rendezvous.cancelled", rdv.getId(), event);
    }
}
