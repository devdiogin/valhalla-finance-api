package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.BillRequestDto;
import com.devdioge.valhallafinance.dto.BillResponseDto;
import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import com.devdioge.valhallafinance.service.BillService;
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

    @GetMapping
    public ResponseEntity<List<BillResponseDto>> findAll() {
        List<BillResponseDto> billResponseDtoList = billService.findAll();
        return ResponseEntity.ok(billResponseDtoList);
    }

    // Buscar todos faturamento pelo Id do Cliente
    @GetMapping("/{id}/billings")
    public ResponseEntity<List<BillResponseDto>> findByCustomerId(@PathVariable Long id) {
        List<BillResponseDto> billResponseDtoList = billService.findByCustomerId(id);
        return ResponseEntity.ok(billResponseDtoList);
    }

    // Buscar faturamento por Metodo de pagamento
    @GetMapping("/payment-method/{paymentMethod}")
    public ResponseEntity<List<BillResponseDto>> findByPaymentMethod(@PathVariable PaymentMethod paymentMethod) {
        List<BillResponseDto> billResponseDtoList = billService.findByPaymentMethod(paymentMethod);
        return ResponseEntity.ok(billResponseDtoList);
    }

    // Buscar faturamento por Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BillResponseDto>> findByStatus(@PathVariable BillingStatus status) {
        List<BillResponseDto> billResponseDtoList = billService.findByStatus(status);
        return ResponseEntity.ok(billResponseDtoList);
    }

    // Buscar faturamento em interalos de data
    @GetMapping("/due-date/{month}/{year}")
    public ResponseEntity<List<BillResponseDto>> findByMonthAndYear(@PathVariable Long month, @PathVariable Long year) {
        List<BillResponseDto> billResponseDtoList = billService.findByMonthAndYear(month, year);
        return ResponseEntity.ok(billResponseDtoList);
    }

    // Criar faturamento pelo id da pessoa
    @PostMapping("/{id}/billings")
    public ResponseEntity<BillRequestDto> create(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        var billDto = billService.create(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(billDto);
    }

    // Atualizar Dados do Faturamento
    @PutMapping("/{id}")
    public ResponseEntity<BillRequestDto> update(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        BillRequestDto billRequestDto = billService.update(id, dto);
        return ResponseEntity.ok(billRequestDto);
    }

    // Atualizar Dados Parcialmente (Status)
    @PatchMapping("/{id}")
    public ResponseEntity<BillRequestDto> partialUpdate(@PathVariable Long id, @RequestBody @Valid BillRequestDto dto) {
        BillRequestDto billRequestDto = billService.partialUpdate(id, dto);
        return ResponseEntity.ok(billRequestDto);
    }

    // Deletar Faturamento
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        billService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
