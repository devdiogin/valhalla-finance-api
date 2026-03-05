package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.entity.CustomerEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private CustomerRepository customerRepository;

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

    // Criar faturamento pelo id da pessoa
    @Transactional
    public BillDto create(Long id, BillDto dto) {
        CustomerEntity customerEntity = customerRepository.findById(id)
                .orElseThrow();
        BillEntity entity = new BillEntity();

        entity.setDueDate(dto.dueDate());
        entity.setAmount(dto.amount());
        entity.setPaymentDate(dto.paymentDate());
        entity.setStatus(BillingStatus.PENDING);
        entity.setCustomer(customerEntity);

        BillEntity saved = billRepository.save(entity);
        return toDto(saved);
    }

    // Atualiza Dados do faturamento
    @Transactional
    public BillDto update(Long id, BillDto dto) {
        BillEntity entity = billRepository.getReferenceById(id);
        entity.setDueDate(dto.dueDate());
        entity.setAmount(dto.amount());
        entity.setPaymentDate(dto.paymentDate());
        entity.setPaymentMethod(dto.paymentMethod());
        entity.setStatus(dto.status());

        BillEntity saved = billRepository.save(entity);
        return toDto(saved);
    }

    // Atualizar Dados Parcialmente (Status)
    @Transactional
    public BillDto partialUpdate(Long id, BillDto dto) {
        BillEntity entity = billRepository.getReferenceById(id);
        entity.setStatus(dto.status());
        // Se a fatura for paga, gerar nova fatura
        if (entity.getStatus() == BillingStatus.PAID) {
            entity.setPaymentDate(LocalDate.now());
            entity.setPaymentMethod(dto.paymentMethod());
            generationNextBills(entity);
        }
        return toDto(entity);
    }

    // Função para criar a próxima fatura
    private void generationNextBills(BillEntity bill) {
        BillEntity newBill = new BillEntity();
        newBill.setDueDate(bill.getDueDate().plusMonths(1));
        newBill.setAmount(bill.getAmount());
        newBill.setStatus(BillingStatus.PENDING);
        newBill.setCustomer(bill.getCustomer());

        billRepository.save(newBill);
    }

    // Deletar faturamento
    @Transactional
    public BillDto delete(Long id) {
        BillEntity entity = billRepository.findById(id)
                .orElseThrow();
        billRepository.delete(entity);
        return toDto(entity);
    }
}
