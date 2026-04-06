package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.model.BillEntity;
import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface BillRepository extends JpaRepository<BillEntity, Long> {

    List<BillEntity> findByCustomerId(Long id);
    List<BillEntity> findByStatus(BillingStatus status);
    List<BillEntity> findByAmount(BigDecimal amount);
    List<BillEntity> findByDueDate(LocalDate dueDate);

    @Query("""
    SELECT b FROM BillEntity b
    WHERE FUNCTION('DAY', b.dueDate) = :day
      AND FUNCTION('MONTH', b.dueDate) = :month
    """)
    List<BillEntity> findByDayAndMonth(
            @Param("day") Integer day,
            @Param("month") Integer month
    );

    @Query("""
    SELECT b FROM BillEntity b
    WHERE FUNCTION('MONTH', b.dueDate) = :month
    """)
    List<BillEntity> findByMonth(
            @Param("month") Integer month
    );
}
