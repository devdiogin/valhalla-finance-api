package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.CustomerRequestDto;
import com.devdioge.valhallafinance.dto.CustomerResponseDto;
import com.devdioge.valhallafinance.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
@Tag(name = "Customer", description = "Gerenciamento de Clientes")
public class CustomerController {

    private final CustomerService customerService;

    @Operation(summary = "Listar todos os Clientes ativo")
    @GetMapping
    public ResponseEntity<Page<CustomerResponseDto>> findAllByIsActive(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<CustomerResponseDto> customerDto = customerService.findAllByIsActive(pageable);
        return ResponseEntity.ok().body(customerDto);
    }

    @Operation(summary = "Buscar Clientes por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @GetMapping("/id/{id}")
    public ResponseEntity<CustomerResponseDto> findById(@PathVariable Long id) {
        var customerDto = customerService.findById(id);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Buscar Cliente por nome")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @GetMapping("/name/{name}")
    public ResponseEntity<CustomerResponseDto> findByName(@PathVariable String name) {
        var customerDto = customerService.findByName(name);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Buscar Cliente por responsável legal")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @GetMapping("/legal-representative/{legalRepresentative}")
    public ResponseEntity<CustomerResponseDto> findByLegalRepresentative(@PathVariable String legalRepresentative) {
        var customerDto = customerService.findByLegalRepresentative(legalRepresentative);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Buscar Cliente por documento do responsável legal")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @GetMapping("/legal-representative-document/{document}")
    public ResponseEntity<CustomerResponseDto> findByLegalRepresentativeDocument(@PathVariable String document) {
        var customerDto = customerService.findByLegalRepresentativeDocument(document);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Buscar Cliente por telefone")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @GetMapping("/phone/{phone}")
    public ResponseEntity<CustomerResponseDto> findByPhone(@RequestParam String phone) {
        var customerDto = customerService.findByPhone(phone);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Buscar Cliente por e-mail")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @GetMapping("/email/{email}")
    public ResponseEntity<CustomerResponseDto> findByEmail(@RequestParam String email) {
        var customerDto = customerService.findByEmail(email);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Criar novo cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente já existe", content = @Content)
    })
    @PostMapping
    public ResponseEntity<CustomerResponseDto> create(@RequestBody @Valid CustomerRequestDto dto) {
        var customerDto = customerService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerDto);
    }

    @Operation(summary = "Atualizar dados do Cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> update(@PathVariable Long id, @RequestBody @Valid CustomerRequestDto dto) {
       var customerDto =  customerService.update(id, dto);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Atualizar dados parcialmente do cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @PatchMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> partialUpdate(@PathVariable Long id, @RequestBody @Valid CustomerRequestDto dto) {
        var customerDto = customerService.partialUpdate(id, dto);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Atualizar status do Cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @PatchMapping("/active/{id}")
    public ResponseEntity<CustomerResponseDto> partialUpdateStatus(@PathVariable Long id, @RequestBody CustomerRequestDto dto) {
        var customerDto = customerService.partialUpdateStatus(id, dto);
        return ResponseEntity.ok(customerDto);
    }

    @Operation(summary = "Deletar cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.delete(id);
        return  ResponseEntity.noContent().build();
    }
}
