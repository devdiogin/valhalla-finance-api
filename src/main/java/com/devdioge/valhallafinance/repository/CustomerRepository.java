package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    Optional<CustomerEntity> findByName(String name);
    Optional<CustomerEntity> findByLegalRepresentative(String legalRepresentative);
    Optional<CustomerEntity> findByPhone(String phone);

}
