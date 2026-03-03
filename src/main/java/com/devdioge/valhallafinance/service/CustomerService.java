package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.entity.CustomerEntity;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // Conversor Entity -> DTO
    private CustomerDto toDto(CustomerEntity entity) {
        return new CustomerDto(
                entity.getId(),
                entity.getName(),
                entity.getLegalRepresentative(),
                entity.getLegalRepresentativeDocument(),
                entity.getPhone(),
                entity.getEmail(),
                entity.getBillings()
        );
    }

    // Buscar todos Clientes
    @Transactional(readOnly = true)
    public Page<CustomerDto> findAll(Pageable pageable) {
       return customerRepository.findAll(pageable)
                .map(this::toDto);
    }

    // Buscar Cliente por id
    @Transactional(readOnly = true)
    public CustomerDto findById(Long id) {
        return customerRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com ID: " + id));
    }

    // Buscar Cliente por nome
    @Transactional(readOnly = true)
    public CustomerDto findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        return customerRepository.findByName(name)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com nome: " + name));
    }

    // Buscar Cliente por Responsavel
    @Transactional(readOnly = true)
    public CustomerDto findByLegalRepresentative(String legalRepresentative) {
        if (legalRepresentative == null || legalRepresentative.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do responsável não pode ser vazio");
        }
        return customerRepository.findByLegalRepresentative(legalRepresentative)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com responsável: " + legalRepresentative));
    }

    // Buscar Cliente por telefone
    @Transactional(readOnly = true)
    public CustomerDto findByPhone(String phone) {
        return customerRepository.findByPhone(phone)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com telefone: " + phone));
    }

    // Inserir novo Cliente
    @Transactional
    public CustomerDto create(CustomerDto dto) {
        CustomerEntity entity = new CustomerEntity ();
        entity.setName(dto.name());
        entity.setLegalRepresentative(dto.legalRepresentative());
        entity.setLegalRepresentativeDocument(dto.legalRepresentativeDocument());
        entity.setPhone(dto.phone());
        entity.setEmail(dto.email());

        CustomerEntity saved = customerRepository.save(entity);
        return toDto(saved);
    }
}
