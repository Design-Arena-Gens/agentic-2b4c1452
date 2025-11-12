package com.erp.financial.web;

import com.erp.financial.domain.Payment;
import com.erp.financial.service.PaymentService;
import com.erp.financial.web.dto.PaymentRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) { this.paymentService = paymentService; }

    @PostMapping("/payables/{payableId}")
    public Payment payPayable(@PathVariable Long payableId, @Valid @RequestBody PaymentRequest request) {
        return paymentService.payPayable(payableId, request.getAmount(), request.getDate(), request.getMethod());
    }

    @PostMapping("/receivables/{receivableId}")
    public Payment receiveReceivable(@PathVariable Long receivableId, @Valid @RequestBody PaymentRequest request) {
        return paymentService.receiveReceivable(receivableId, request.getAmount(), request.getDate(), request.getMethod());
    }
}
