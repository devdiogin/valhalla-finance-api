package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Buscar todos Clientes
    @GetMapping
    public Page<CustomerDto> findAll(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return customerService.findAll(pageable);
    }

    // Buscar Cliente por id
    @GetMapping("/id/{id}")
    public CustomerDto findById(@PathVariable Long id) {
        return customerService.findById(id);
    }

    // Buscar Cliente por nome
    @GetMapping("/name/{name}")
    public CustomerDto findByName(@PathVariable String name) {
        return customerService.findByName(name);
    }

    // Buscar Cliente por Responsavel
    @GetMapping("/legal-representative/{legalRepresentative}")
    public CustomerDto findByLegalRepresentative(@PathVariable String legalRepresentative) {
        return customerService.findByLegalRepresentative(legalRepresentative);
    }

    // Buscar Cliente por Documento
    @GetMapping("legal-representative-document/{document}")
    public CustomerDto findByLegalRepresentativeDocument(@PathVariable String document) {
        return customerService.findByLegalRepresentativeDocument(document);
    }

    // Buscar Cliente por telefone
    @GetMapping("/phone/{phone}")
    public CustomerDto findByPhone(@PathVariable String phone) {
        return customerService.findByPhone(phone);
    }

    // Buscar Cliente por email
    @GetMapping("/email/{email}")
    public CustomerDto findByEmail(@PathVariable String email) {
        return customerService.findByEmail(email);
    }

    // Inserir novo Cliente
    @PostMapping
    public CustomerDto create(@RequestBody CustomerDto dto) {
        return customerService.create(dto);
    }

    // Atualizar Dados do Cliente
    @PutMapping("/{id}")
    public CustomerDto update(@PathVariable Long id, @RequestBody CustomerDto dto) {
        return customerService.update(id, dto);
    }

    // Deletar Cliente
    @DeleteMapping("/{id}")
    public CustomerDto delete(@PathVariable Long id) {
        return  customerService.delete(id);
    }
}
