package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.entity.BillEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<BillEntity, Long> {
}
