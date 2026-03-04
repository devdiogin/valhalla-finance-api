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
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        BillEntity entity = new BillEntity();

        entity.setDueDate(dto.dueDate());
        entity.setAmount(dto.amount());
        entity.setPaymentDate(dto.paymentDate());
        entity.setStatus(dto.status());
        entity.setPaymentMethod(dto.paymentMethod());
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

    // Deletar faturamento
    @Transactional
    public BillDto delete(Long id) {
        BillEntity entity = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        billRepository.delete(entity);
        return toDto(entity);
    }

    // Função para geração automaticamente das faturas
    @Scheduled(cron = "0 0 2 * * ?") // todo dia ás 2h
    @Transactional
    public void generationNextBills() {
        List<BillEntity> billList = billRepository.findByDueDate(LocalDate.now());
        for (var bill : billList) {
            BillEntity newBill = new BillEntity();
            bill.setDueDate(newBill.getDueDate().plusMonths(1));
            bill.setAmount(newBill.getAmount());
            bill.setPaymentDate(newBill.getPaymentDate());
            bill.setStatus(BillingStatus.PENDING);
            bill.setPaymentMethod(newBill.getPaymentMethod());

            billRepository.save(newBill);
        }
    }
}
