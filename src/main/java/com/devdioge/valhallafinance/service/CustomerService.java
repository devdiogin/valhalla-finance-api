package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.entity.CustomerEntity;
import com.devdioge.valhallafinance.exception.DuplicateElementException;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ModelMapper modelMapper;

    // Construtor para Pasta de Test
    public CustomerService(CustomerRepository customerRepository, ModelMapper modelMapper) {
        this.customerRepository = customerRepository;
        this.modelMapper = modelMapper;
    }


    // Buscar todos Clientes
    @Transactional(readOnly = true)
    public Page<CustomerDto> findAll(Pageable pageable) {
        Page<CustomerEntity> result = customerRepository.findAll(pageable);
       return result.map(customerEntity -> modelMapper.map(customerEntity, CustomerDto.class));
    }

    // Buscar Cliente por id
    @Transactional(readOnly = true)
    public CustomerDto findById(Long id) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' nao encontrado"));;
        return modelMapper.map(customerEntity, CustomerDto.class);
    }

    // Buscar Cliente por nome
    @Transactional(readOnly = true)
    public CustomerDto findByName(String name) {
        var customerEntity = customerRepository.findByNameIgnoreCase(name)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com nome: '" + name + "' nao encontrado."));
        return modelMapper.map(customerEntity, CustomerDto.class);

    }

    // Buscar Cliente por Responsavel
    @Transactional(readOnly = true)
    public CustomerDto findByLegalRepresentative(String legalRepresentative) {
        var customerEntity = customerRepository.findByLegalRepresentativeIgnoreCase(legalRepresentative)
                .orElseThrow(() -> new ElementNotFoundException("Responsavel: '" + legalRepresentative + "' nao encontrado."));
        return modelMapper.map(customerEntity, CustomerDto.class);
    }

    // Buscar cliente por documento
    @Transactional(readOnly = true)
    public CustomerDto findByLegalRepresentativeDocument(String document) {
        var customerEntity = customerRepository.findByLegalRepresentativeDocument(document)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com documento: '" + document + "' nao encontrado."));
        return modelMapper.map(customerEntity, CustomerDto.class);

    }

    // Buscar Cliente por telefone
    @Transactional(readOnly = true)
    public CustomerDto findByPhone(String phone) {
        var customerEntity = customerRepository.findByPhone(phone)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com phone: '" + phone + "' encontrado."));
        return modelMapper.map(customerEntity, CustomerDto.class);

    }

    // Buscar cliente por email
    @Transactional(readOnly = true)
    public CustomerDto findByEmail(String email) {
        var customerEntity = customerRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com email: '" + email + "' nao encontrado."));
        return modelMapper.map(customerEntity, CustomerDto.class);

    }

    // Inserir novo Cliente
    @Transactional
    public CustomerDto create(CustomerDto dto) {
        if (customerRepository.existsByName(dto.getName())) {
            throw new DuplicateElementException("Cliente com nome '" + dto.getName() + "' já existe");
        }
        if (customerRepository.existsByLegalRepresentativeDocument(dto.getLegalRepresentativeDocument())) {
            throw new DuplicateElementException("Cliente com documento: '" + dto.getLegalRepresentativeDocument() + "' ja existe");
        }
        var customerEntity = modelMapper.map(dto, CustomerEntity.class);

        customerRepository.save(customerEntity);
        return modelMapper.map(customerEntity, CustomerDto.class);
    }

    // Atualizar dados do Cliente
    @Transactional
    public CustomerDto update(Long id, CustomerDto dto) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: " + id + " não encontrado"));
        customerEntity.setName(dto.getName());
        customerEntity.setLegalRepresentative(dto.getLegalRepresentative());
        customerEntity.setLegalRepresentativeDocument(dto.getLegalRepresentativeDocument());
        customerEntity.setPhone(dto.getPhone());
        customerEntity.setEmail(dto.getEmail());

        customerRepository.save(customerEntity);
        return modelMapper.map(customerEntity, CustomerDto.class);
    }

    // Atualizar dados do Cliente Parcialmente
    @Transactional
    public CustomerDto partialUpdate(Long id, CustomerDto dto) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: " + id + " não encontrado"));
        customerEntity.setPhone(dto.getPhone());
        customerEntity.setEmail(dto.getEmail());
        customerRepository.save(customerEntity);
        return modelMapper.map(customerEntity, CustomerDto.class);
    }

    // Deletar cliente
    @Transactional
    public void delete(Long id) {
        if (!customerRepository.existsById(id)) {
             throw new ElementNotFoundException("Cliente com ID: " + id + " não com encontrado");
        }
        customerRepository.deleteById(id);
    }
}
