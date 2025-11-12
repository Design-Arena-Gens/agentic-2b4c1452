package com.erp.financial.web;

import com.erp.financial.domain.ChartAccount;
import com.erp.financial.repository.ChartAccountRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chart-accounts")
@CrossOrigin
public class ChartAccountController {
    private final ChartAccountRepository repository;

    public ChartAccountController(ChartAccountRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ChartAccount> list() { return repository.findAll(); }

    @PostMapping
    public ChartAccount create(@Valid @RequestBody ChartAccount account) { return repository.save(account); }

    @PutMapping("/{id}")
    public ResponseEntity<ChartAccount> update(@PathVariable Long id, @Valid @RequestBody ChartAccount body) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setCode(body.getCode());
                    existing.setName(body.getName());
                    existing.setType(body.getType());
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
