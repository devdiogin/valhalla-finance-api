package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.mapper.BillMapper;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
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

    // Buscar todos faturamentos
    @Transactional(readOnly = true)
    public List<BillDto> findAll() {
        var bill = billRepository.findAll();
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada");
        }

        return bill.stream().map(BillMapper::toDto)
                .toList();
    }

    // Buscar todos faturamento pelo Id do Cliente
    @Transactional(readOnly = true)
    public List<BillDto> findByCustomerId(Long id) {
        customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado."));
        return billRepository.findByCustomerId(id)
                .stream().map(BillMapper::toDto).toList();
    }

    // Buscar faturamento por Metodo de pagamento
    @Transactional(readOnly = true)
    public List<BillDto> findByPaymentMethod(PaymentMethod paymentMethod) {
        var bill = billRepository.findByPaymentMethod(paymentMethod);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("faturas com Metodo de Pagamento: '" + paymentMethod + "' Não encontrado.");
        }
        return bill.stream().map(BillMapper::toDto).toList();
    }

    // Buscar faturamento por Status
    @Transactional(readOnly = true)
    public List<BillDto> findByStatus(BillingStatus status) {
        var bill = billRepository.findByStatus(status);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("faturas com Status: '" + status + "' Não encontrada.");
        }
        return bill.stream().map(BillMapper::toDto).toList();
    }

    // Buscar faturamento por Data de Vencimento
    @Transactional(readOnly = true)
    public List<BillDto> findByDueDate(LocalDate dueDate) {
        var bill = billRepository.findByDueDate(dueDate);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("faturas com Data de Vencimento: '" + dueDate + "' Não encontrada.");
        }
        return bill.stream().map(BillMapper::toDto).toList();
    }

    // Buscar faturamento em interalos de data
    @Transactional(readOnly = true)
    public List<BillDto> findByMonthAndYear(Long month, Long year) {
        var bills = billRepository.findByMonthAndYear(month, year);
        if (bills.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura do mês: '" + month + " de" + year + "' .");
        }
        return bills.stream().map(BillMapper::toDto).toList();
    }

    // Criar faturamento pelo id da pessoa
    @Transactional
    public BillDto create(Long id, BillDto dto) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente nao encontrado."));

        var entity = BillMapper.toEntity(dto);
        entity.setCustomer(customerEntity);

        BillEntity saved = billRepository.save(entity);
        return BillMapper.toDto(saved);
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
        return BillMapper.toDto(saved);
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
        return BillMapper.toDto(entity);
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
        BillMapper.toDto(entity);
    }
}
