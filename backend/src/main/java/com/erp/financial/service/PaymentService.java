package com.erp.financial.service;

import com.erp.financial.domain.Payment;
import com.erp.financial.domain.Payable;
import com.erp.financial.domain.Receivable;
import com.erp.financial.domain.enums.DocumentStatus;
import com.erp.financial.repository.PaymentRepository;
import com.erp.financial.repository.PayableRepository;
import com.erp.financial.repository.ReceivableRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final PayableRepository payableRepository;
    private final ReceivableRepository receivableRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          PayableRepository payableRepository,
                          ReceivableRepository receivableRepository) {
        this.paymentRepository = paymentRepository;
        this.payableRepository = payableRepository;
        this.receivableRepository = receivableRepository;
    }

    @Transactional
    public Payment payPayable(Long payableId, BigDecimal amount, LocalDate date, String method) {
        Payable payable = payableRepository.findById(payableId)
                .orElseThrow(() -> new IllegalArgumentException("Payable not found"));
        Payment payment = new Payment();
        payment.setAmount(amount);
        payment.setPaymentDate(date);
        payment.setMethod(method);
        payment.setPayable(payable);
        Payment saved = paymentRepository.save(payment);
        // naive: mark as PAID if amount >= doc amount
        if (amount.compareTo(payable.getAmount()) >= 0) {
            payable.setStatus(DocumentStatus.PAID);
        } else if (amount.signum() > 0) {
            payable.setStatus(DocumentStatus.PARTIALLY_PAID);
        }
        payableRepository.save(payable);
        return saved;
    }

    @Transactional
    public Payment receiveReceivable(Long receivableId, BigDecimal amount, LocalDate date, String method) {
        Receivable receivable = receivableRepository.findById(receivableId)
                .orElseThrow(() -> new IllegalArgumentException("Receivable not found"));
        Payment payment = new Payment();
        payment.setAmount(amount);
        payment.setPaymentDate(date);
        payment.setMethod(method);
        payment.setReceivable(receivable);
        Payment saved = paymentRepository.save(payment);
        if (amount.compareTo(receivable.getAmount()) >= 0) {
            receivable.setStatus(DocumentStatus.PAID);
        } else if (amount.signum() > 0) {
            receivable.setStatus(DocumentStatus.PARTIALLY_PAID);
        }
        receivableRepository.save(receivable);
        return saved;
    }
}
