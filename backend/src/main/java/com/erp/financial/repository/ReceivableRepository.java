package com.erp.financial.repository;

import com.erp.financial.domain.Receivable;
import com.erp.financial.domain.enums.DocumentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ReceivableRepository extends JpaRepository<Receivable, Long> {
    List<Receivable> findByDueDateBetween(LocalDate from, LocalDate to);
    List<Receivable> findByStatus(DocumentStatus status);
}
