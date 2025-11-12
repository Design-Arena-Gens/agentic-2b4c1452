package com.erp.financial.web;

import com.erp.financial.domain.Payable;
import com.erp.financial.domain.Receivable;
import com.erp.financial.repository.PayableRepository;
import com.erp.financial.repository.ReceivableRepository;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/cashflow")
@CrossOrigin
public class CashflowController {
    private final PayableRepository payableRepository;
    private final ReceivableRepository receivableRepository;

    public CashflowController(PayableRepository payableRepository, ReceivableRepository receivableRepository) {
        this.payableRepository = payableRepository;
        this.receivableRepository = receivableRepository;
    }

    @GetMapping("/summary")
    public Map<String, Object> summary(@RequestParam String from, @RequestParam String to) {
        LocalDate start = LocalDate.parse(from);
        LocalDate end = LocalDate.parse(to);
        List<Payable> payables = payableRepository.findByDueDateBetween(start, end);
        List<Receivable> receivables = receivableRepository.findByDueDateBetween(start, end);
        BigDecimal totalPayables = payables.stream().map(Payable::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalReceivables = receivables.stream().map(Receivable::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("from", from);
        result.put("to", to);
        result.put("totalPayables", totalPayables);
        result.put("totalReceivables", totalReceivables);
        result.put("net", totalReceivables.subtract(totalPayables));
        return result;
    }
}
