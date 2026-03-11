package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.service.BillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping
    public ResponseEntity<List<BillDto>> findAll() {
        List<BillDto> billDtoList = billService.findAll();
        return ResponseEntity.ok(billDtoList);
    }

    // Buscar todos faturamento pelo Id do Cliente
    @GetMapping("/{id}/billings")
    public ResponseEntity<List<BillDto>> findByCustomerId(@PathVariable Long id) {
        List<BillDto> billDtoList = billService.findByCustomerId(id);
        return ResponseEntity.ok(billDtoList);
    }

    // Buscar faturamento por Metodo de pagamento
    @GetMapping("/payment-method/{paymentMethod}")
    public ResponseEntity<List<BillDto>> findByPaymentMethod(@PathVariable PaymentMethod paymentMethod) {
        List<BillDto> billDtoList = billService.findByPaymentMethod(paymentMethod);
        return ResponseEntity.ok(billDtoList);
    }

    // Buscar faturamento por Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BillDto>> findByStatus(@PathVariable BillingStatus status) {
        List<BillDto> billDtoList = billService.findByStatus(status);
        return ResponseEntity.ok(billDtoList);
    }

    // Buscar faturamento por Data de Vencimento
    @GetMapping("/due-date/{dueDate}")
    public ResponseEntity<List<BillDto>> findByDueDate(@PathVariable LocalDate dueDate) {
        List<BillDto> billDtoList = billService.findByDueDate(dueDate);
        return ResponseEntity.ok(billDtoList);
    }

    // Buscar faturamento em interalos de data
    @GetMapping("/due-date/{month}/{year}")
    public ResponseEntity<List<BillDto>> findByMonthAndYear(@PathVariable Long month, @PathVariable Long year) {
        List<BillDto> billDtoList = billService.findByMonthAndYear(month, year);
        return ResponseEntity.ok(billDtoList);
    }

    // Criar faturamento pelo id da pessoa
    @PostMapping("/{id}/billings")
    public ResponseEntity<BillDto> create(@PathVariable Long id, @RequestBody @Valid BillDto dto) {
        billService.create(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // Atualizar Dados do Faturamento
    @PutMapping("/{id}")
    public ResponseEntity<BillDto> update(@PathVariable Long id, @RequestBody @Valid BillDto dto) {
        BillDto billDto = billService.update(id, dto);
        return ResponseEntity.ok(billDto);
    }

    // Atualizar Dados Parcialmente (Status)
    @PatchMapping("/{id}")
    public ResponseEntity<BillDto> partialUpdate(@PathVariable Long id, @RequestBody BillDto dto) {
        BillDto billDto = billService.partialUpdate(id, dto);
        return ResponseEntity.ok(billDto);
    }

    // Deletar Faturamento
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        billService.delete(id);
        return ResponseEntity.ok("Fatura deletada com sucesso!");
    }
}
