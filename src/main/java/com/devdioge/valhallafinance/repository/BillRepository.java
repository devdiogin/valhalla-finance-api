package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.model.BillEntity;
import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface BillRepository extends JpaRepository<BillEntity, Long> {

    List<BillEntity> findByCustomerId(Long id);
    List<BillEntity> findByStatus(BillingStatus status);
    List<BillEntity> findByAmount(BigDecimal amount);

    @Query("SELECT b FROM BillEntity b WHERE MONTH(b.dueDate) = :month AND YEAR(b.dueDate) = :year")
    List<BillEntity> findByMonthAndYear(Long month, Long year);
}
