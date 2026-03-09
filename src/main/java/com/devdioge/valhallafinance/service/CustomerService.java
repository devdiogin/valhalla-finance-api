package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.entity.CustomerEntity;
import com.devdioge.valhallafinance.exception.DuplicateElementException;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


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
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' nao encontrado"));
    }

    // Buscar Cliente por nome
    @Transactional(readOnly = true)
    public CustomerDto findByName(String name) {
        return customerRepository.findByNameContainingIgnoreCase(name)
                .map(this::toDto)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com nome: '" + name + "' nao encontrado."));
    }

    // Buscar Cliente por Responsavel
    @Transactional(readOnly = true)
    public CustomerDto findByLegalRepresentative(String legalRepresentative) {
        return customerRepository.findByLegalRepresentativeContainingIgnoreCase(legalRepresentative)
                .map(this::toDto)
                .orElseThrow(() -> new ElementNotFoundException("Responsavel: '" + legalRepresentative + "' nao encontrado."));
    }

    // Buscar cliente por documento
    @Transactional(readOnly = true)
    public CustomerDto findByLegalRepresentativeDocument(String document) {
        return customerRepository.findByLegalRepresentativeDocumentContainingIgnoreCase(document)
                .map(this::toDto)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com documento: '" + document + "' nao encontrado."));
    }

    // Buscar Cliente por telefone
    @Transactional(readOnly = true)
    public CustomerDto findByPhone(String phone) {
        return customerRepository.findByPhone(phone)
                .map(this::toDto)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com phone: '" + phone + "' encontrado."));
    }

    // Buscar cliente por email
    @Transactional(readOnly = true)
    public CustomerDto findByEmail(String email) {
        return customerRepository.findByEmailContainingIgnoreCase(email)
                .map(this::toDto)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com email: '" + email + "' nao encontrado."));
    }

    // Inserir novo Cliente
    @Transactional
    public CustomerDto create(CustomerDto dto) {
        if (customerRepository.existsByName(dto.name())) {
            throw new DuplicateElementException("Cliente com nome '" + dto.name() + "' já existe");
        }
        if (customerRepository.existsByLegalRepresentativeDocument(dto.legalRepresentativeDocument())) {
            throw new DuplicateElementException("Cliente com documento: '" + dto.legalRepresentativeDocument() + "' ja existe");
        }

        CustomerEntity entity = new CustomerEntity();
        entity.setName(dto.name());
        entity.setLegalRepresentative(dto.legalRepresentative());
        entity.setLegalRepresentativeDocument(dto.legalRepresentativeDocument());
        entity.setPhone(dto.phone());
        entity.setEmail(dto.email());

        CustomerEntity saved = customerRepository.save(entity);
        return toDto(saved);
    }

    // Atualizar dados do Cliente
    @Transactional
    public CustomerDto update(Long id, CustomerDto dto) {
        CustomerEntity entity = customerRepository.getReferenceById(id);
        entity.setName(dto.name());
        entity.setLegalRepresentative(dto.legalRepresentative());
        entity.setLegalRepresentativeDocument(dto.legalRepresentativeDocument());
        entity.setPhone(dto.phone());
        entity.setEmail(dto.email());

        CustomerEntity saved = customerRepository.save(entity);
        return toDto(saved);
    }

    // Atualizar dados do Cliente Parcialmente
    @Transactional
    public CustomerDto partialUpdate(Long id, CustomerDto dto) {
        CustomerEntity entity = customerRepository.getReferenceById(id);
        entity.setPhone(dto.phone());
        entity.setEmail(dto.email());

        CustomerEntity saved = customerRepository.save(entity);
        return toDto(saved);
    }

    // Deletar cliente
    @Transactional
    public void delete(Long id) {
        CustomerEntity entity = customerRepository.findById(id)
                .orElseThrow( () -> new ElementNotFoundException("Cliente com ID: " + id + "não com encontrado"));
        customerRepository.delete(entity);
        toDto(entity);
    }
}
