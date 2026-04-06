package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.bill.BillRequestDto;
import com.devdioge.valhallafinance.dto.bill.BillResponseDto;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.mapper.BillMapper;
import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillService {

    private final BillRepository billRepository;
    private final CustomerRepository customerRepository;
    private final BillMapper billMapper;
    private final NextBillsService nextBillsService;

    // Criar faturamento pelo id da pessoa
    @Transactional
    public BillResponseDto create(Long id, BillRequestDto dto) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente nao encontrado."));

        var bill = billMapper.toEntity(dto);

        // vencimento 30 dias depois, após a criação
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusMonths(1);

        bill.setDueDate(dueDate);
        bill.setStatus(BillingStatus.PENDING);
        bill.setCustomer(customer);

        var saved = billRepository.save(bill);
        return billMapper.toResponse(saved);
    }

    // Buscar todos faturamentos
    @Transactional(readOnly = true)
    public Page<BillResponseDto> findAll(Pageable pageable) {
        var billings = billRepository.findAll(pageable).map(billMapper::toResponse);
        if (billings.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada");
        }
        return billings;
    }

    // Buscar todos faturamento pelo Id do Cliente
    @Transactional(readOnly = true)
    public List<BillResponseDto> findByCustomerId(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado.");
        }
        var billings = billRepository.findByCustomerId(id);

        return billMapper.toResponseList(billings);
    }

    // Buscar faturas pelo valor
    @Transactional(readOnly = true)
    public List<BillResponseDto> findByAmount(BigDecimal amount) {
        var billings = billRepository.findByAmount(amount);
        if (billings.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada.");
        }
        return billMapper.toResponseList(billings);
    }

    // Buscar faturamento por Status
    @Transactional(readOnly = true)
    public List<BillResponseDto> findByStatus(BillingStatus status) {
        var billings = billRepository.findByStatus(status);
        if (billings.isEmpty()) {
            throw new ElementNotFoundException("faturas com Status: '" + status + "' Não encontrada.");
        }
        return billMapper.toResponseList(billings);
    }

    // Buscar faturamento data de vencimento
    @Transactional(readOnly = true)
    public List<BillResponseDto> findByDueDate(LocalDate dueDate) {
        var billings = billRepository.findByDueDate(dueDate);
        if (billings.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada: '" + dueDate);
        }
        return billMapper.toResponseList(billings);
    }

    // Buscar por dia e mes
    @Transactional(readOnly = true)

    public List<BillResponseDto> findByDayAndMonth(Integer day, Integer month) {
        var billings = billRepository.findByDayAndMonth(day, month);
        if (billings.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada");
        }
        return billMapper.toResponseList(billings);
    }

    // Buscar por mes
    @Transactional(readOnly = true)

    public List<BillResponseDto> findByMonth(Integer month) {
        var billings = billRepository.findByMonth(month);
        if (billings.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada");
        }
        return billMapper.toResponseList(billings);
    }

    // Atualiza Dados do faturamento
    @Transactional
    public BillResponseDto update(Long id, BillRequestDto dto) {
        var bill = billRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Nenhuma fatura com Id: '" + id + " não encontrado"));

        billMapper.updateBill(dto, bill);

        var saved = billRepository.save(bill);
        return billMapper.toResponse(saved);
    }

    // Atualizar Dados Parcialmente (Status)
    @Transactional
    public BillResponseDto partialUpdate(Long id, BillRequestDto dto) {
        var bill = billRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Nenhuma fatura com Id: '" + id + " não encontrado"));
        bill.setStatus(dto.status());

        // Se a fatura for paga, gerar nova fatura
        if (bill.getStatus() == BillingStatus.PAID) {
            nextBillsService.generationNextBills(bill);
        }
        var saved = billRepository.save(bill);

        return billMapper.toResponse(saved);
    }

    // Deletar faturamento
    @Transactional
    public void delete(Long id) {
        if (!billRepository.existsById(id)) {
            throw new ElementNotFoundException("Nenhuma fatura com Id: '" + id + " não encontrado");
        }
        billRepository.deleteById(id);
    }
}
