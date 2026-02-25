package com.devdioge.valhallafinance.repository;

import com.devdioge.valhallafinance.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {
}
