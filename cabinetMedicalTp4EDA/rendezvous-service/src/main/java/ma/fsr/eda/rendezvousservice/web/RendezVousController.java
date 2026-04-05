package ma.fsr.eda.rendezvousservice.web;

import java.util.List;
import ma.fsr.eda.rendezvousservice.model.RendezVous;
import ma.fsr.eda.rendezvousservice.service.RendezVousService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/api/v1/rendezvous")
@RequiredArgsConstructor
public class RendezVousController {

    private final RendezVousService service;

    @GetMapping
    public List<RendezVous> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public RendezVous getById(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping("/patient/{id}")
    public List<RendezVous> getByPatientId(@PathVariable("id") String patientId) {
        return service.getByPatientId(patientId);
    }

    @GetMapping("/medecin/{id}")
    public List<RendezVous> getByMedecinId(@PathVariable("id") String medecinId) {
        return service.getByMedecinId(medecinId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RendezVous create(@RequestBody RendezVous rendezVous) {
        return service.create(rendezVous);
    }

    @PutMapping("/{id}/statut")
    public RendezVous updateStatus(@PathVariable String id, @RequestBody StatutUpdateRequest request) {
        return service.updateStatus(id, request.getStatus());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
