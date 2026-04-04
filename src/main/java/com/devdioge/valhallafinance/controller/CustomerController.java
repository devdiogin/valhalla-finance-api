package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.customer.CustomerRequestDto;
import com.devdioge.valhallafinance.dto.customer.CustomerResponseDto;
import com.devdioge.valhallafinance.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.Inet4Address;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
@Tag(name = "1- Customer", description = "Operações de cliente")
public class CustomerController {

    private final CustomerService customerService;

    @Operation(summary = "Criar novo cliente")
    @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso")
    @ApiResponse(responseCode = "404", description = "Cliente já existe", content = @Content)
    @PostMapping
    public ResponseEntity<CustomerResponseDto> create(@RequestBody @Valid CustomerRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.create(dto));
    }

    @Operation(summary = "Listar todos os Clientes ativo")
    @GetMapping
    public ResponseEntity<Page<CustomerResponseDto>> findAllByIsActive(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(customerService.findAllByIsActive(pageable));
    }

    @Operation(summary = "Listar todos os Clientes inativos")
    @GetMapping("/inative")
    public ResponseEntity<Page<CustomerResponseDto>> findAllByIsInative(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(customerService.findAllByIsInative(pageable));
    }

    @Operation(summary = "Buscar Clientes por ID")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/id/{id}")
    public ResponseEntity<CustomerResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.findById(id));
    }

    @Operation(summary = "Buscar Cliente por nome")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/name/{name}")
    public ResponseEntity<List<CustomerResponseDto>> findByName(@PathVariable String name) {
        return ResponseEntity.ok(customerService.findByNameContainingIgnoreCase(name));
    }

    @Operation(summary = "Buscar Cliente por data de nascimento")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/date-birth/{date}")
    public ResponseEntity<List<CustomerResponseDto>> findByDateOfBirth(@PathVariable LocalDate date) {
        return ResponseEntity.ok(customerService.findByDateOfBirth(date));
    }

    @Operation(summary = "Buscar Cliente por dia e mes de nascimento")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/day-month/{day}/{month}")
    public ResponseEntity<List<CustomerResponseDto>> findByDayAndMonth(@PathVariable Integer day, @PathVariable Integer month) {
        return ResponseEntity.ok(customerService.findByDayAndMonth(day, month));
    }

    @Operation(summary = "Buscar Cliente por mes de nascimento")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("month/{month}")
    public ResponseEntity<List<CustomerResponseDto>> findByDayAndMonth(@PathVariable Integer month) {
        return ResponseEntity.ok(customerService.findByMonth(month));
    }

    @Operation(summary = "Buscar Cliente por responsável legal")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/legal-representative/{legalRepresentative}")
    public ResponseEntity<List<CustomerResponseDto>> findByLegalRepresentative(@PathVariable String legalRepresentative) {;
        return ResponseEntity.ok(customerService.findByLegalRepresentativeContainingIgnoreCase(legalRepresentative));
    }

    @Operation(summary = "Buscar Cliente por documento do responsável legal")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/legal-representative-document/{document}")
    public ResponseEntity<CustomerResponseDto> findByLegalRepresentativeDocument(@PathVariable String document) {
        return ResponseEntity.ok(customerService.findByLegalRepresentativeDocument(document));
    }

    @Operation(summary = "Buscar Cliente por telefone")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/phone/{phone}")
    public ResponseEntity<List<CustomerResponseDto>> findByPhone(@PathVariable String phone) {
        return ResponseEntity.ok(customerService.findByPhoneContainingIgnoreCase(phone));
    }

    @Operation(summary = "Buscar Cliente por e-mail")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/email/{email}")
    public ResponseEntity<List<CustomerResponseDto>> findByEmail(@PathVariable String email) {
        return ResponseEntity.ok(customerService.findByEmailContainingIgnoreCase(email));
    }

    @Operation(summary = "Atualizar dados do Cliente")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> update(@PathVariable Long id, @RequestBody @Valid CustomerRequestDto dto) {
        return ResponseEntity.ok(customerService.update(id, dto));
    }

    @Operation(summary = "Atualizar dados parcialmente do cliente")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @PatchMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> partialUpdate(@PathVariable Long id, @RequestBody @Valid CustomerRequestDto dto) {
        return ResponseEntity.ok(customerService.partialUpdate(id, dto));
    }

    @Operation(summary = "Atualizar status do Cliente")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @PatchMapping("/active/{id}")
    public ResponseEntity<CustomerResponseDto> partialUpdateStatus(@PathVariable Long id, @RequestBody CustomerRequestDto dto) {
        return ResponseEntity.ok(customerService.partialUpdateStatus(id, dto));
    }

    @Operation(summary = "Deletar cliente")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
