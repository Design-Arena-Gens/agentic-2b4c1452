package com.erp.financial.web;

import com.erp.financial.domain.CostCenter;
import com.erp.financial.repository.CostCenterRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cost-centers")
@CrossOrigin
public class CostCenterController {
    private final CostCenterRepository repository;

    public CostCenterController(CostCenterRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CostCenter> list() { return repository.findAll(); }

    @PostMapping
    public CostCenter create(@Valid @RequestBody CostCenter body) { return repository.save(body); }

    @PutMapping("/{id}")
    public ResponseEntity<CostCenter> update(@PathVariable Long id, @Valid @RequestBody CostCenter body) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setCode(body.getCode());
                    existing.setName(body.getName());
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
