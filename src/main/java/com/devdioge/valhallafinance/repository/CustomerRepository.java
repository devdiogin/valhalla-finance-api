package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    Optional<CustomerEntity> findByNameIgnoreCase(String name);
    Optional<CustomerEntity> findByLegalRepresentativeIgnoreCase(String legalRepresentative);
    Optional<CustomerEntity> findByLegalRepresentativeDocumentIgnoreCase(String document);
    Optional<CustomerEntity> findByPhone(String phone);
    Optional<CustomerEntity> findByEmailIgnoreCase(String email);

    boolean existsByName(String name);
    boolean existsByLegalRepresentativeDocument(String document);

}
