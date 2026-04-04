package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.customer.CustomerRequestDto;
import com.devdioge.valhallafinance.dto.customer.CustomerResponseDto;
import com.devdioge.valhallafinance.exception.DuplicateElementException;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.mapper.CustomerMapper;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    // Inserir novo Cliente
    @Transactional
    public CustomerResponseDto create(CustomerRequestDto dto) {
        if (customerRepository.existsByName(dto.name())) {
            throw new DuplicateElementException("Cliente com nome '" + dto.name() + "' já existe");
        }
        if (customerRepository.existsByLegalRepresentativeDocument(dto.legalRepresentativeDocument())) {
            throw new DuplicateElementException("Cliente com documento: '" + dto.legalRepresentativeDocument() + "' ja existe");
        }
        var customer = customerMapper.toEntity(dto);
        customer.setActive(true);

        var saved = customerRepository.save(customer);
        return customerMapper.toResponse(saved);
    }

    // Buscar todos Clientes ativos
    @Transactional(readOnly = true)
    public Page<CustomerResponseDto> findAllByIsActive(Pageable pageable) {
        return customerRepository.findAllByActiveTrue(pageable).map(customerMapper::toResponse);
    }

    // Buscar Clientes inativos
    @Transactional(readOnly = true)
    public Page<CustomerResponseDto> findAllByIsInative(Pageable pageable) {
        return customerRepository.findAllByActiveFalse(pageable).map(customerMapper::toResponse);
    }

    // Buscar Cliente por id
    @Transactional(readOnly = true)
    public CustomerResponseDto findById(Long id) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' nao encontrado"));;
        return customerMapper.toResponse(customer);
    }

    // Buscar Cliente por nome
    @Transactional(readOnly = true)
    public List<CustomerResponseDto> findByNameContainingIgnoreCase(String name) {
        var customers = customerRepository.findByNameContainingIgnoreCase(name);
        if (customers.isEmpty()) {
            throw new ElementNotFoundException("Cliente com nome: '" + name + "' nao encontrado.");
        }
        return customerMapper.toResponseList(customers);
    }

    // Buscar por data de nascimento
    @Transactional(readOnly = true)
    public List<CustomerResponseDto> findByDateOfBirth(LocalDate date) {
        var customers = customerRepository.findByDateOfBirth(date);
        if (customers.isEmpty()) {
            throw new ElementNotFoundException("Cliente com data de nascimento: '" + date + "' nao encontrado.");
        }
        return customerMapper.toResponseList(customers);
    }

    // Buscar por dia e mes nascimento
    @Transactional(readOnly = true)

    public List<CustomerResponseDto> findByDayAndMonth(Integer day, Integer month) {
        var customers = customerRepository.findByDayAndMonth(day, month);
        if (customers.isEmpty()) {
            throw new ElementNotFoundException("Cliente não encontrado.");
        }
        return customerMapper.toResponseList(customers);
    }

    // Buscar por mes de nascimento
    @Transactional(readOnly = true)

    public List<CustomerResponseDto> findByMonth(Integer month) {
        var customers = customerRepository.findByMonth(month);
        if (customers.isEmpty()) {
            throw new ElementNotFoundException("Cliente não encontrado.");
        }
        return customerMapper.toResponseList(customers);
    }

    // Buscar Cliente por Responsavel
    @Transactional(readOnly = true)
    public List<CustomerResponseDto> findByLegalRepresentativeContainingIgnoreCase(String legalRepresentative) {
        var customers = customerRepository.findByLegalRepresentativeContainingIgnoreCase(legalRepresentative);
        if (customers.isEmpty()) {
            throw new ElementNotFoundException("Responsavel: '" + legalRepresentative + "' nao encontrado.");
        }
        return customerMapper.toResponseList(customers);
    }

    // Buscar cliente por documento
    @Transactional(readOnly = true)
    public CustomerResponseDto findByLegalRepresentativeDocument(String document) {
        var customer = customerRepository.findByLegalRepresentativeDocument(document)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com documento: '" + document + "' nao encontrado."));
        return customerMapper.toResponse(customer);
    }

    // Buscar Cliente por telefone
    @Transactional(readOnly = true)
    public List<CustomerResponseDto> findByPhoneContainingIgnoreCase(String phone) {
        var customers = customerRepository.findByPhoneContainingIgnoreCase(phone);
        if (customers.isEmpty()) {
            throw new ElementNotFoundException("Cliente com phone: '" + phone + "' não encontrado.");
        }
        return customerMapper.toResponseList(customers);

    }

    // Buscar cliente por email
    @Transactional(readOnly = true)
    public List<CustomerResponseDto> findByEmailContainingIgnoreCase(String email) {
        var customers = customerRepository.findByEmailContainingIgnoreCase(email);
        if (customers.isEmpty()) {
            throw new ElementNotFoundException("Cliente com email: '" + email + "' não encontrado.");
        }
        return customerMapper.toResponseList(customers);
    }

    // Atualizar dados do Cliente
    @Transactional
    public CustomerResponseDto update(Long id, CustomerRequestDto dto) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado"));
        customerMapper.updateCustomer(dto, customer);

        var saved = customerRepository.save(customer);
        return customerMapper.toResponse(saved);
    }

    // Atualizar dados do Cliente Parcialmente
    @Transactional
    public CustomerResponseDto partialUpdate(Long id, CustomerRequestDto dto) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado"));

        customer.setPhone(dto.phone());
        customer.setEmail(dto.email());

        var saved = customerRepository.save(customer);
        return customerMapper.toResponse(saved);
    }

    // Atualizar status do cliente
    @Transactional
    public CustomerResponseDto partialUpdateStatus(Long id, CustomerRequestDto dto) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado"));

        customer.setActive(dto.active());

        var saved = customerRepository.save(customer);
        return customerMapper.toResponse(saved);
    }

    // Deletar cliente
    @Transactional
    public void delete(Long id) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado"));
        customerEntity.delete(id);
    }
}
