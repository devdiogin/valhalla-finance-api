package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Buscar todos Clientes
    @GetMapping
    public ResponseEntity<Page<CustomerDto>> findAll(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<CustomerDto> customerDto = customerService.findAll(pageable);
        return ResponseEntity.ok().body(customerDto);
    }

    // Buscar Cliente por id
    @GetMapping("/id/{id}")
    public ResponseEntity<CustomerDto> findById(@PathVariable Long id) {
        CustomerDto customerDto = customerService.findById(id);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por nome
    @GetMapping("/name/{name}")
    public ResponseEntity<CustomerDto> findByName(@PathVariable String name) {
        CustomerDto customerDto = customerService.findByName(name);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por Responsavel
    @GetMapping("/legal-representative/{legalRepresentative}")
    public ResponseEntity<CustomerDto> findByLegalRepresentative(@PathVariable String legalRepresentative) {
        CustomerDto customerDto = customerService.findByLegalRepresentative(legalRepresentative);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por Documento
    @GetMapping("legal-representative-document/{document}")
    public ResponseEntity<CustomerDto> findByLegalRepresentativeDocument(@PathVariable String document) {
        CustomerDto customerDto = customerService.findByLegalRepresentativeDocument(document);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por telefone
    @GetMapping("/phone/{phone}")
    public ResponseEntity<CustomerDto> findByPhone(@PathVariable String phone) {
        CustomerDto customerDto = customerService.findByPhone(phone);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por email
    @GetMapping("/email/{email}")
    public ResponseEntity<CustomerDto> findByEmail(@PathVariable String email) {
        CustomerDto customerDto = customerService.findByEmail(email);
        return ResponseEntity.ok(customerDto);
    }

    // Inserir novo Cliente
    @PostMapping
    public ResponseEntity<CustomerDto> create(@RequestBody @Valid CustomerDto dto) {
        customerService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // Atualizar Dados do Cliente
    @PutMapping("/{id}")
    public ResponseEntity<CustomerDto> update(@PathVariable Long id, @RequestBody @Valid CustomerDto dto) {
       CustomerDto customerDto =  customerService.update(id, dto);
        return ResponseEntity.ok(customerDto);
    }

    // Atualizar dados do Cliente Parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<CustomerDto> partialUpdate(@PathVariable Long id, @RequestBody CustomerDto dto) {
        CustomerDto customerDto = customerService.partialUpdate(id, dto);
        return ResponseEntity.ok(customerDto);
    }

    // Deletar Cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        customerService.delete(id);
        return  ResponseEntity.ok("Cliente deletado com sucesso!");
    }
}
