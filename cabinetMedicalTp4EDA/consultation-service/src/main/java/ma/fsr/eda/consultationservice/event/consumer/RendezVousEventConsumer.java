package ma.fsr.eda.consultationservice.event.consumer;

import ma.fsr.eda.consultationservice.event.dto.RendezVousCreatedEvent;
import ma.fsr.eda.consultationservice.service.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RendezVousEventConsumer {

    private final ConsultationService service;

    @KafkaListener(
        topics = "rendezvous.created",
        groupId = "consultation-group",
        properties = {"spring.json.value.default.type=ma.fsr.eda.consultationservice.event.dto.RendezVousCreatedEvent"}
    )
    public void consume(RendezVousCreatedEvent event) {
        service.createConsultationFromRdv(event);
    }
}
