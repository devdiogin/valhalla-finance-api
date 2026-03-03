package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.entity.BillEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillRepository extends JpaRepository<BillEntity, Long> {

    List<BillEntity> findByCustomerId(Long id);
}
