package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BillRepository extends JpaRepository<BillEntity, Long> {

    List<BillEntity> findByCustomerId(Long id);
    List<BillEntity> findByPaymentMethod(PaymentMethod paymentMethod);
    List<BillEntity> findByStatus(BillingStatus status);
    List<BillEntity> findByDueDate(LocalDate dueDate);

    @Override
    Optional<BillEntity> findById(Long id);
}
