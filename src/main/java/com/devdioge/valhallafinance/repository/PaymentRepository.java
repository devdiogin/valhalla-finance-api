package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.model.PaymentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {

    Page<PaymentEntity> findByAmount(BigDecimal amount, Pageable pageable);
}
