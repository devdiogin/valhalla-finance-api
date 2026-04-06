package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.model.CustomerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    Page<CustomerEntity> findAllByActiveTrue(Pageable pageable);
    Page<CustomerEntity> findAllByActiveFalse(Pageable pageable);
    List<CustomerEntity> findByNameContainingIgnoreCase(String name);
    List<CustomerEntity> findByLegalRepresentativeContainingIgnoreCase(String legalRepresentative);
    Optional<CustomerEntity> findByLegalRepresentativeDocument(String document);
    List<CustomerEntity> findByPhoneContainingIgnoreCase(String phone);
    List<CustomerEntity> findByEmailContainingIgnoreCase(String email);
    List<CustomerEntity> findByDateOfBirth(LocalDate dateOfBirth);

    boolean existsByName(String name);
    boolean existsByLegalRepresentativeDocument(String document);

    @Query("""
    SELECT c FROM CustomerEntity c
    WHERE FUNCTION('DAY', c.dateOfBirth) = :day
      AND FUNCTION('MONTH', c.dateOfBirth) = :month
    """)
    List<CustomerEntity> findByDayAndMonth(
            @Param("day") Integer day,
            @Param("month") Integer month
    );

    @Query("""
    SELECT c FROM CustomerEntity c
    WHERE FUNCTION('MONTH', c.dateOfBirth) = :month
    """)
    List<CustomerEntity> findByMonth(
            @Param("month") Integer month
    );

}
