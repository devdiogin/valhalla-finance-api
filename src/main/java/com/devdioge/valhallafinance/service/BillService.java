package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.entity.CustomerEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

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
        if (!customerRepository.existsById(id)) {
            throw new ElementNotFoundException("Cliente com ID:' " + id + "' Não encontrado.");
        }
        return billRepository.findByCustomerId(id)
                .stream().map(this::toDto).toList();
    }

    // Buscar faturamento por Metodo de pagamento
    @Transactional(readOnly = true)
    public List<BillDto> findByPaymentMethod(PaymentMethod paymentMethod) {
        if (!billRepository.existsByPaymentMethod(paymentMethod)) {
            throw new ElementNotFoundException("faturas com Metodo de Pagamento: '" + paymentMethod + "' Não encontrado.");
        }
        return billRepository.findByPaymentMethod(paymentMethod)
                .stream().map(this::toDto).toList();
    }

    // Buscar faturamento por Status
    @Transactional(readOnly = true)
    public List<BillDto> findByStatus(BillingStatus status) {
        if (!billRepository.existsByStatus(status)) {
            throw new ElementNotFoundException("faturas com Status: '" + status + "' Não encontrado.");
        }
        return billRepository.findByStatus(status)
                .stream().map(this::toDto).toList();
    }

    // Buscar faturamento por Data de Vencimento
    @Transactional(readOnly = true)
    public List<BillDto> findByDueDate(LocalDate dueDate) {
        if (!billRepository.existsByDueDate(dueDate)) {
            throw new ElementNotFoundException("faturas com Data de Vencimento: '" + dueDate + "' Não encontrada.");
        }
        return billRepository.findByDueDate(dueDate)
                .stream().map(this::toDto).toList();
    }

    // Buscar faturamento em interalos de data
    @Transactional(readOnly = true)
    public List<BillDto> findByDueDateBetween(LocalDate dateStart, LocalDate dateEnd) {
        var bills = billRepository.findByDueDateBetween(dateStart, dateEnd);
        if (bills.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada entre: '" + dateStart + " e " + dateEnd + "' .");
        }
        return bills.stream().map(this::toDto).toList();
    }

    // Criar faturamento pelo id da pessoa
    @Transactional
    public BillDto create(Long id, BillDto dto) {
        CustomerEntity customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente nao encontrado."));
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
    public void delete(Long id) {
        BillEntity entity = billRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Fatura com Id: '" + id + "' não encontrado"));
        billRepository.delete(entity);
        toDto(entity);
    }
}
