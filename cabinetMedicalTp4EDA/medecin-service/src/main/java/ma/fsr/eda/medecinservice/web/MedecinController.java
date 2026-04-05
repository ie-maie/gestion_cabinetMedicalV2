package ma.fsr.eda.medecinservice.web;

import java.util.List;
import ma.fsr.eda.medecinservice.model.Medecin;
import ma.fsr.eda.medecinservice.service.MedecinService;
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
@RequestMapping("/internal/api/v1/medecins")
@RequiredArgsConstructor
public class MedecinController {

    private final MedecinService service;

    @GetMapping
    public List<Medecin> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Medecin getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medecin create(@RequestBody Medecin medecin) {
        return service.create(medecin);
    }

    @PutMapping("/{id}")
    public Medecin update(@PathVariable String id, @RequestBody Medecin medecin) {
        return service.update(id, medecin);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
