package com.erp.financial.repository;

import com.erp.financial.domain.ChartAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ChartAccountRepository extends JpaRepository<ChartAccount, Long> {
    Optional<ChartAccount> findByCode(String code);
}
