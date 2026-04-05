package ma.fsr.eda.rendezvousservice.event.consumer;

import ma.fsr.eda.rendezvousservice.event.dto.FactureFailedEvent;
import ma.fsr.eda.rendezvousservice.service.RendezVousService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FactureEventConsumer {

    private final RendezVousService service;

    @KafkaListener(
        topics = "facture.failed",
        groupId = "rendezvous-group",
        properties = {"spring.json.value.default.type=ma.fsr.eda.rendezvousservice.event.dto.FactureFailedEvent"}
    )
    public void consume(FactureFailedEvent event) {
        service.cancelLatestCreatedByConsultationFailure(event.getConsultationId(), event.getReason());
    }
}
