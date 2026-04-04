package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.model.CustomerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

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

    boolean existsByName(String name);
    boolean existsByLegalRepresentativeDocument(String document);

}
