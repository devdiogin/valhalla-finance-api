package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.bill.BillRequestDto;
import com.devdioge.valhallafinance.dto.bill.BillResponseDto;
import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import com.devdioge.valhallafinance.service.BillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bill")
@RequiredArgsConstructor
@Tag(name = "2 - Faturas", description = "Operações de faturas")
public class BillController {

    private final BillService billService;

    @Operation(summary = "Criar fatura para um cliente")
    @ApiResponse(responseCode = "201", description = "Fatura criada com sucesso")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @PostMapping("/{id}/billings")
    public ResponseEntity<BillResponseDto> create(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(billService.create(id, dto));
    }

    @Operation(summary = "Listar todas faturas")
    @GetMapping
    public ResponseEntity<List<BillResponseDto>> findAll() {
        List<BillResponseDto> billResponseDtoList = billService.findAll();
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Buscar faturas pelo Id do cliente")
    @ApiResponse(responseCode = "200", description = "Faturas encontradas")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    @GetMapping("/{id}/billings")
    public ResponseEntity<List<BillResponseDto>> findByCustomerId(@PathVariable Long id) {
        List<BillResponseDto> billResponseDtoList = billService.findByCustomerId(id);
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Buscar faturas por método de pagamento")
    @ApiResponse(responseCode = "200", description = "Faturas encontradas")
    @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    @GetMapping("/payment-method/{paymentMethod}")
    public ResponseEntity<List<BillResponseDto>> findByPaymentMethod(@PathVariable PaymentMethod paymentMethod) {
        List<BillResponseDto> billResponseDtoList = billService.findByPaymentMethod(paymentMethod);
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Buscar faturas por status")
    @ApiResponse(responseCode = "200", description = "Faturas encontradas")
    @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BillResponseDto>> findByStatus(@PathVariable BillingStatus status) {
        List<BillResponseDto> billResponseDtoList = billService.findByStatus(status);
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Buscar faturas por mês e ano de vencimento")
    @ApiResponse(responseCode = "200", description = "Faturas encontradas")
    @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    @GetMapping("/due-date/{month}/{year}")
    public ResponseEntity<List<BillResponseDto>> findByMonthAndYear(@PathVariable Long month, @PathVariable Long year) {
        List<BillResponseDto> billResponseDtoList = billService.findByMonthAndYear(month, year);
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Atualizar dados da fatura")
    @ApiResponse(responseCode = "200", description = "Fatura encontrada")
    @ApiResponse(responseCode = "404", description = "Fatura não encontrada", content = @Content)
    @PutMapping("/{id}")
    public ResponseEntity<BillResponseDto> update(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        return ResponseEntity.ok( billService.update(id, dto));
    }

    @Operation(summary = "Atualizar status da fatura")
    @ApiResponse(responseCode = "200", description = "Fatura encontrada")
    @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    @PatchMapping("/{id}")
    public ResponseEntity<BillResponseDto> partialUpdate(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        return ResponseEntity.ok(billService.partialUpdate(id, dto));
    }

    @Operation(summary = "Deletar fatura")
    @ApiResponse(responseCode = "204", description = "Faturas deletada")
    @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        billService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
