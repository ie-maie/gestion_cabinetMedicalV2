package ma.fsr.eda.consultationservice.web;

import java.util.List;
import ma.fsr.eda.consultationservice.model.Consultation;
import ma.fsr.eda.consultationservice.service.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/api/v1/consultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationService service;

    @GetMapping
    public List<Consultation> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Consultation getById(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping("/rendezvous/{id}")
    public List<Consultation> getByRendezVousId(@PathVariable("id") String rendezVousId) {
        return service.getByRendezVousId(rendezVousId);
    }
}
