package ma.fsr.eda.billingservice.service;

import java.time.LocalDateTime;
import ma.fsr.eda.billingservice.event.dto.ConsultationCreatedEvent;
import ma.fsr.eda.billingservice.event.producer.BillingEventProducer;
import ma.fsr.eda.billingservice.model.Facture;
import ma.fsr.eda.billingservice.repository.FactureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BillingService {

    private final FactureRepository repository;
    private final BillingEventProducer eventProducer;
    @Value("${billing.force-failure:false}")
    private boolean forceFailure;

    @Transactional
    public void generateFacture(ConsultationCreatedEvent event) {
        try {
            if (forceFailure) {
                throw new RuntimeException("Echec force de facturation pour test Saga");
            }
            Facture facture = new Facture();
            facture.setConsultationId(event.getConsultationId());
            facture.setPatientId(event.getPatientId());
            facture.setMontant(200.0);
            facture.setStatut("CREATED");
            facture.setDateCreation(LocalDateTime.now());
            Facture saved = repository.save(facture);
            eventProducer.publishFactureCreated(saved);
        } catch (Exception ex) {
            eventProducer.publishFactureFailed(event.getConsultationId(), "Erreur generation facture");
        }
    }

    public java.util.List<Facture> getAll() {
        return repository.findAll();
    }

    public Facture getById(String id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Facture introuvable: " + id));
    }
}
