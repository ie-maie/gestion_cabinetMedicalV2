package ma.fsr.eda.billingservice.event.consumer;

import ma.fsr.eda.billingservice.event.dto.ConsultationCreatedEvent;
import ma.fsr.eda.billingservice.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConsultationEventConsumer {

    private final BillingService billingService;

    @KafkaListener(
        topics = "consultation.created",
        groupId = "billing-group",
        properties = {"spring.json.value.default.type=ma.fsr.eda.billingservice.event.dto.ConsultationCreatedEvent"}
    )
    public void consume(ConsultationCreatedEvent event) {
        billingService.generateFacture(event);
    }
}
