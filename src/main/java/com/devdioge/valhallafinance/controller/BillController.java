package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import com.devdioge.valhallafinance.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;

    // Buscar todos faturamento pelo Id do Cliente
    @GetMapping("/{id}/billings")
    public List<BillDto> findByCustomerId(@PathVariable Long id) {
        return billService.findByCustomerId(id);
    }

    // Buscar faturamento por Metodo de pagamento
    @GetMapping("/payment-method/{paymentMethod}")
    public List<BillDto> findByPaymentMethod(@PathVariable PaymentMethod paymentMethod) {
        return billService.findByPaymentMethod(paymentMethod);
    }

    // Buscar faturamento por Status
    @GetMapping("/status/{status}")
    public List<BillDto> findByStatus(@PathVariable BillingStatus status) {
        return billService.findByStatus(status);
    }

    // Buscar faturamento por Data de Vencimento
    @GetMapping("/due-date/{dueDate}")
    public List<BillDto> findByDueDate(@PathVariable LocalDate dueDate) {
        return billService.findByDueDate(dueDate);
    }

    // Criar faturamento pelo id da pessoa
    @PostMapping("/{id}/billings")
    public BillDto create(@PathVariable Long id, @RequestBody BillDto dto) {
        return billService.create(id, dto);
    }

    // Atualizar Dados do Faturamento
    @PutMapping("/{id}")
    public BillDto update(@PathVariable Long id, @RequestBody BillDto dto) {
        return billService.update(id, dto);
    }

    // Atualizar Dados Parcialmente (Status)
    @PatchMapping("/{id}")
    public BillDto partialUpdate(@PathVariable Long id, @RequestBody BillDto dto) {
        return billService.partialUpdate(id, dto);
    }

    // Deletar Faturamento
    @DeleteMapping("/{id}")
    public BillDto delete(@PathVariable Long id) {
        return billService.delete(id);
    }
}
