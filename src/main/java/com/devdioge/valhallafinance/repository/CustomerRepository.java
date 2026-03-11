package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    Optional<CustomerEntity> findByNameContainingIgnoreCase(String name);
    Optional<CustomerEntity> findByLegalRepresentativeContainingIgnoreCase(String legalRepresentative);
    Optional<CustomerEntity> findByLegalRepresentativeDocumentContainingIgnoreCase(String document);
    Optional<CustomerEntity> findByPhone(String phone);
    Optional<CustomerEntity> findByEmailContainingIgnoreCase(String email);

    boolean existsByName(String name);
    boolean existsByLegalRepresentativeDocument(String document);

}
