package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import com.devdioge.valhallafinance.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    // Conversor Entity -> DTO
    private BillDto toDto(BillEntity entity) {
        return new BillDto(entity.getId(),
                entity.getDueDate(),
                entity.getAmount(),
                entity.getPaymentDate(),
                entity.getStatus(),
                entity.getPaymentMethod());
    }

    // Buscar todos faturamento pelo Id do Cliente
    @Transactional(readOnly = true)
    public List<BillDto> findByCustomerId(Long id) {
        return billRepository.findByCustomerId(id)
                .stream().map(this::toDto).toList();
    }


    // Buscar faturamento por Metodo de pagamento
    @Transactional(readOnly = true)
    public List<BillDto> findByPaymentMethod(PaymentMethod paymentMethod) {
        return billRepository.findByPaymentMethod(paymentMethod)
                .stream().map(this::toDto).toList();
    }

    // Buscar faturamento por Status
    @Transactional(readOnly = true)
    public List<BillDto> findByStatus(BillingStatus status) {
        return billRepository.findByStatus(status)
                .stream().map(this::toDto).toList();
    }

    // Buscar faturamento por Data de Vencimento
    @Transactional(readOnly = true)
    public List<BillDto> findByDueDate(LocalDate dueDate) {
        return billRepository.findByDueDate(dueDate)
                .stream().map(this::toDto).toList();
    }
}
