package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.BillRequestDto;
import com.devdioge.valhallafinance.dto.BillResponseDto;
import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import com.devdioge.valhallafinance.service.BillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bill")
@RequiredArgsConstructor
public class BillController {

    private final BillService billService;

    @Operation(summary = "Listar todas faturas")
    @GetMapping
    public ResponseEntity<List<BillResponseDto>> findAll() {
        List<BillResponseDto> billResponseDtoList = billService.findAll();
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Buscar faturas pelo Id do cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Faturas encontradas"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @GetMapping("/{id}/billings")
    public ResponseEntity<List<BillResponseDto>> findByCustomerId(@PathVariable Long id) {
        List<BillResponseDto> billResponseDtoList = billService.findByCustomerId(id);
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Buscar faturas por método de pagamento")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Faturas encontradas"),
            @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    })
    @GetMapping("/payment-method/{paymentMethod}")
    public ResponseEntity<List<BillResponseDto>> findByPaymentMethod(@PathVariable PaymentMethod paymentMethod) {
        List<BillResponseDto> billResponseDtoList = billService.findByPaymentMethod(paymentMethod);
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Buscar faturas por status")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Faturas encontradas"),
            @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    })
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BillResponseDto>> findByStatus(@PathVariable BillingStatus status) {
        List<BillResponseDto> billResponseDtoList = billService.findByStatus(status);
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Buscar faturas por mês e ano de vencimento")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Faturas encontradas"),
            @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    })
    @GetMapping("/due-date/{month}/{year}")
    public ResponseEntity<List<BillResponseDto>> findByMonthAndYear(@PathVariable Long month, @PathVariable Long year) {
        List<BillResponseDto> billResponseDtoList = billService.findByMonthAndYear(month, year);
        return ResponseEntity.ok(billResponseDtoList);
    }

    @Operation(summary = "Criar fatura para um cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Fatura criada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado", content = @Content)
    })
    @PostMapping("/{id}/billings")
    public ResponseEntity<BillRequestDto> create(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        var billDto = billService.create(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(billDto);
    }

    @Operation(summary = "Atualizar dados da fatura")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fatura encontrada"),
            @ApiResponse(responseCode = "404", description = "Fatura não encontrada", content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<BillRequestDto> update(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        BillRequestDto billRequestDto = billService.update(id, dto);
        return ResponseEntity.ok(billRequestDto);
    }

    @Operation(summary = "Atualizar status da fatura")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fatura encontrada"),
            @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    })
    @PatchMapping("/{id}")
    public ResponseEntity<BillRequestDto> partialUpdate(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        BillRequestDto billRequestDto = billService.partialUpdate(id, dto);
        return ResponseEntity.ok(billRequestDto);
    }

    @Operation(summary = "Deletar fatura")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Faturas deletada"),
            @ApiResponse(responseCode = "404", description = "Nenhuma fatura encontrada", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        billService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
