package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.model.CustomerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    Page<CustomerEntity> findAllByActiveTrue(Pageable pageable);
    Optional<CustomerEntity> findByNameIgnoreCase(String name);
    Optional<CustomerEntity> findByLegalRepresentativeIgnoreCase(String legalRepresentative);
    Optional<CustomerEntity> findByLegalRepresentativeDocument(String document);
    Optional<CustomerEntity> findByPhoneIgnoreCase(String phone);
    Optional<CustomerEntity> findByEmailIgnoreCase(String email);

    boolean existsByName(String name);
    boolean existsByLegalRepresentativeDocument(String document);

}
