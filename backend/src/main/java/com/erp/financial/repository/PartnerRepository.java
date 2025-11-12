package com.erp.financial.repository;

import com.erp.financial.domain.Partner;
import com.erp.financial.domain.enums.PartnerType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PartnerRepository extends JpaRepository<Partner, Long> {
    List<Partner> findByType(PartnerType type);
}
