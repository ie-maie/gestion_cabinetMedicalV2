package ma.fsr.eda.billingservice.web;

import java.util.List;
import ma.fsr.eda.billingservice.model.Facture;
import ma.fsr.eda.billingservice.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/api/v1/factures")
@RequiredArgsConstructor
public class FactureController {

    private final BillingService service;

    @GetMapping
    public List<Facture> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Facture getById(@PathVariable String id) {
        return service.getById(id);
    }
}
