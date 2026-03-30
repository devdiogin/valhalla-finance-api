package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.CustomerRequestDto;
import com.devdioge.valhallafinance.dto.CustomerResponseDto;
import com.devdioge.valhallafinance.model.CustomerEntity;
import com.devdioge.valhallafinance.exception.DuplicateElementException;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    // Buscar todos Clientes
    @Transactional(readOnly = true)
    public Page<CustomerResponseDto> findAllByIsActive(Pageable pageable) {
        Page<CustomerEntity> result = customerRepository.findAllByActiveTrue(pageable);
       return result.map(customerEntity -> modelMapper.map(customerEntity, CustomerResponseDto.class));
    }

    // Buscar Cliente por id
    @Transactional(readOnly = true)
    public CustomerResponseDto findById(Long id) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' nao encontrado"));;
        return modelMapper.map(customerEntity, CustomerResponseDto.class);
    }

    // Buscar Cliente por nome
    @Transactional(readOnly = true)
    public CustomerResponseDto findByName(String name) {
        var customerEntity = customerRepository.findByNameIgnoreCase(name)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com nome: '" + name + "' nao encontrado."));
        return modelMapper.map(customerEntity, CustomerResponseDto.class);

    }

    // Buscar Cliente por Responsavel
    @Transactional(readOnly = true)
    public CustomerResponseDto findByLegalRepresentative(String legalRepresentative) {
        var customerEntity = customerRepository.findByLegalRepresentativeIgnoreCase(legalRepresentative)
                .orElseThrow(() -> new ElementNotFoundException("Responsavel: '" + legalRepresentative + "' nao encontrado."));
        return modelMapper.map(customerEntity, CustomerResponseDto.class);
    }

    // Buscar cliente por documento
    @Transactional(readOnly = true)
    public CustomerResponseDto findByLegalRepresentativeDocument(String document) {
        var customerEntity = customerRepository.findByLegalRepresentativeDocument(document)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com documento: '" + document + "' nao encontrado."));
        return modelMapper.map(customerEntity, CustomerResponseDto.class);

    }

    // Buscar Cliente por telefone
    @Transactional(readOnly = true)
    public CustomerResponseDto findByPhone(String phone) {
        var customerEntity = customerRepository.findByPhoneIgnoreCase(phone)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com phone: '" + phone + "' não encontrado."));
        return modelMapper.map(customerEntity, CustomerResponseDto.class);

    }

    // Buscar cliente por email
    @Transactional(readOnly = true)
    public CustomerResponseDto findByEmail(String email) {
        var customerEntity = customerRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com email: '" + email + "' não encontrado."));
        return modelMapper.map(customerEntity, CustomerResponseDto.class);

    }

    // Inserir novo Cliente
    @Transactional
    public CustomerResponseDto create(CustomerRequestDto dto) {
        if (customerRepository.existsByName(dto.getName())) {
            throw new DuplicateElementException("Cliente com nome '" + dto.getName() + "' já existe");
        }
        if (customerRepository.existsByLegalRepresentativeDocument(dto.getLegalRepresentativeDocument())) {
            throw new DuplicateElementException("Cliente com documento: '" + dto.getLegalRepresentativeDocument() + "' ja existe");
        }
        var customerEntity = modelMapper.map(dto, CustomerEntity.class);

        customerRepository.save(customerEntity);
        return modelMapper.map(customerEntity, CustomerResponseDto.class);
    }

    // Atualizar dados do Cliente
    @Transactional
    public CustomerResponseDto update(Long id, CustomerRequestDto dto) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado"));

        customerEntity.setName(dto.getName());
        customerEntity.setLegalRepresentative(dto.getLegalRepresentative());
        customerEntity.setLegalRepresentativeDocument(dto.getLegalRepresentativeDocument());
        customerEntity.setPhone(dto.getPhone());
        customerEntity.setEmail(dto.getEmail());
        customerEntity.setActive(dto.getActive());

        customerRepository.save(customerEntity);
        return modelMapper.map(customerEntity, CustomerResponseDto.class);
    }

    // Atualizar dados do Cliente Parcialmente
    @Transactional
    public CustomerResponseDto partialUpdate(Long id, CustomerRequestDto dto) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado"));

        customerEntity.setPhone(dto.getPhone());
        customerEntity.setEmail(dto.getEmail());

        customerRepository.save(customerEntity);
        return modelMapper.map(customerEntity, CustomerResponseDto.class);
    }

    // Atualizar status do cliente
    @Transactional
    public CustomerResponseDto partialUpdateStatus(Long id, CustomerRequestDto dto) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado"));

        customerEntity.setActive(dto.getActive());

        customerRepository.save(customerEntity);
        return modelMapper.map(customerEntity, CustomerResponseDto.class);
    }

    // Deletar cliente
    @Transactional
    public void delete(Long id) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado"));
        customerEntity.delete(id);
    }

}
