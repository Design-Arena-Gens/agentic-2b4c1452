package com.erp.financial.web;

import com.erp.financial.domain.Partner;
import com.erp.financial.domain.enums.PartnerType;
import com.erp.financial.repository.PartnerRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
@CrossOrigin
public class PartnerController {
    private final PartnerRepository repository;

    public PartnerController(PartnerRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Partner> list(@RequestParam(value = "type", required = false) PartnerType type) {
        return type == null ? repository.findAll() : repository.findByType(type);
    }

    @PostMapping
    public Partner create(@Valid @RequestBody Partner body) { return repository.save(body); }

    @PutMapping("/{id}")
    public ResponseEntity<Partner> update(@PathVariable Long id, @Valid @RequestBody Partner body) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(body.getName());
                    existing.setType(body.getType());
                    existing.setTaxId(body.getTaxId());
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
