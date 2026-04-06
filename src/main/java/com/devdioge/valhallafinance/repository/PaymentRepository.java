package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.model.PaymentEntity;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {

    List<PaymentEntity> findByAmount(BigDecimal amount);
    List<PaymentEntity> findByPaymentDate(LocalDate paymentDate);
    List<PaymentEntity> findByPaymentMethod(PaymentMethod paymentMethod);

    @Query("""
    SELECT p FROM PaymentEntity p
    WHERE FUNCTION('DAY', p.paymentDate) = :day
      AND FUNCTION('MONTH', p.paymentDate) = :month
    """)
    List<PaymentEntity> findByDayAndMonth(
            @Param("day") Integer day,
            @Param("month") Integer month
    );

    @Query("""
    SELECT p FROM PaymentEntity p
    WHERE FUNCTION('MONTH', p.paymentDate) = :month
    """)
    List<PaymentEntity> findByMonth(
            @Param("month") Integer month
    );
}
