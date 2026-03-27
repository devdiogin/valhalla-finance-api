package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.CustomerRequestDto;
import com.devdioge.valhallafinance.dto.CustomerResponseDto;
import com.devdioge.valhallafinance.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    // Buscar todos Clientes
    @GetMapping
    public ResponseEntity<Page<CustomerResponseDto>> findAll(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<CustomerResponseDto> customerDto = customerService.findAll(pageable);
        return ResponseEntity.ok().body(customerDto);
    }

    // Buscar Cliente por id
    @GetMapping("/id/{id}")
    public ResponseEntity<CustomerResponseDto> findById(@PathVariable Long id) {
        var customerDto = customerService.findById(id);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por nome
    @GetMapping("/name/{name}")
    public ResponseEntity<CustomerResponseDto> findByName(@PathVariable String name) {
        var customerDto = customerService.findByName(name);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por Responsavel
    @GetMapping("/legal-representative/{legalRepresentative}")
    public ResponseEntity<CustomerResponseDto> findByLegalRepresentative(@PathVariable String legalRepresentative) {
        var customerDto = customerService.findByLegalRepresentative(legalRepresentative);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por Documento
    @GetMapping("/legal-representative-document/{document}")
    public ResponseEntity<CustomerResponseDto> findByLegalRepresentativeDocument(@PathVariable String document) {
        var customerDto = customerService.findByLegalRepresentativeDocument(document);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por telefone
    @GetMapping("/phone/{phone}")
    public ResponseEntity<CustomerResponseDto> findByPhone(@RequestParam String phone) {
        var customerDto = customerService.findByPhone(phone);
        return ResponseEntity.ok(customerDto);
    }

    // Buscar Cliente por email
    @GetMapping("/email/{email}")
    public ResponseEntity<CustomerResponseDto> findByEmail(@RequestParam String email) {
        var customerDto = customerService.findByEmail(email);
        return ResponseEntity.ok(customerDto);
    }

    // Inserir novo Cliente
    @PostMapping
    public ResponseEntity<CustomerRequestDto> create(@RequestBody @Valid CustomerRequestDto dto) {
        var customerDto = customerService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerDto);
    }

    // Atualizar Dados do Cliente
    @PutMapping("/{id}")
    public ResponseEntity<CustomerRequestDto> update(@PathVariable Long id, @RequestBody @Valid CustomerRequestDto dto) {
       var customerDto =  customerService.update(id, dto);
        return ResponseEntity.ok(customerDto);
    }

    // Atualizar dados do Cliente Parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<CustomerRequestDto> partialUpdate(@PathVariable Long id, @RequestBody @Valid CustomerRequestDto dto) {
        var customerDto = customerService.partialUpdate(id, dto);
        return ResponseEntity.ok(customerDto);
    }

    // Atulizar status do Cliente
    @PatchMapping("/active/{id}")
    public ResponseEntity<CustomerRequestDto> partialUpdateStatus(@PathVariable Long id, @RequestBody CustomerRequestDto dto) {
        var customerDto = customerService.partialUpdateStatus(id, dto);
        return ResponseEntity.ok(customerDto);
    }

    // Deletar Cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.delete(id);
        return  ResponseEntity.noContent().build();
    }
}
