package com.erp.financial.repository;

import com.erp.financial.domain.Payable;
import com.erp.financial.domain.enums.DocumentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface PayableRepository extends JpaRepository<Payable, Long> {
    List<Payable> findByDueDateBetween(LocalDate from, LocalDate to);
    List<Payable> findByStatus(DocumentStatus status);
}
