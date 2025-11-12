package com.erp.financial.web;

import com.erp.financial.domain.Receivable;
import com.erp.financial.domain.enums.DocumentStatus;
import com.erp.financial.repository.ReceivableRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/receivables")
@CrossOrigin
public class ReceivableController {
    private final ReceivableRepository repository;

    public ReceivableController(ReceivableRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Receivable> list(@RequestParam(value = "from", required = false) String from,
                                 @RequestParam(value = "to", required = false) String to,
                                 @RequestParam(value = "status", required = false) DocumentStatus status) {
        if (status != null) return repository.findByStatus(status);
        if (from != null && to != null) return repository.findByDueDateBetween(LocalDate.parse(from), LocalDate.parse(to));
        return repository.findAll();
    }

    @PostMapping
    public Receivable create(@Valid @RequestBody Receivable body) { return repository.save(body); }

    @PutMapping("/{id}")
    public ResponseEntity<Receivable> update(@PathVariable Long id, @Valid @RequestBody Receivable body) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setCustomer(body.getCustomer());
                    existing.setDocumentNumber(body.getDocumentNumber());
                    existing.setIssueDate(body.getIssueDate());
                    existing.setDueDate(body.getDueDate());
                    existing.setAmount(body.getAmount());
                    existing.setStatus(body.getStatus());
                    existing.setAccount(body.getAccount());
                    existing.setCostCenter(body.getCostCenter());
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
