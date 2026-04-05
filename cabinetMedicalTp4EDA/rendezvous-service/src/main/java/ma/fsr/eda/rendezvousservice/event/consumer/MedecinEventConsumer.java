package ma.fsr.eda.rendezvousservice.event.consumer;

import ma.fsr.eda.rendezvousservice.event.dto.MedecinCreatedEvent;
import ma.fsr.eda.rendezvousservice.model.projection.MedecinProjection;
import ma.fsr.eda.rendezvousservice.repository.MedecinProjectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MedecinEventConsumer {

    private final MedecinProjectionRepository repository;

    @KafkaListener(
        topics = "medecin.created",
        groupId = "rendezvous-group",
        properties = {"spring.json.value.default.type=ma.fsr.eda.rendezvousservice.event.dto.MedecinCreatedEvent"}
    )
    public void consume(MedecinCreatedEvent event) {
        MedecinProjection projection = new MedecinProjection();
        projection.setMedecinId(event.getMedecinId());
        projection.setNom(event.getNom());
        projection.setSpecialite(event.getSpecialite());
        repository.save(projection);
    }
}
