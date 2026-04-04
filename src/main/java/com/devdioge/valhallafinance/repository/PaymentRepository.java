package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.model.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {
}
