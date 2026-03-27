package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.BillRequestDto;
import com.devdioge.valhallafinance.dto.BillResponseDto;
import com.devdioge.valhallafinance.model.BillEntity;
import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillService {

    private final BillRepository billRepository;
    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;
    private final NextBillsService nextBillsService;

    // Buscar todos faturamentos
    @Transactional(readOnly = true)
    public List<BillResponseDto> findAll() {
        List<BillEntity> result = billRepository.findAll();
        if (result.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada");
        }
        return result.stream()
                .map(billEntity -> modelMapper.map(billEntity, BillResponseDto.class))
                .toList();
    }

    // Buscar todos faturamento pelo Id do Cliente
    @Transactional(readOnly = true)
    public List<BillResponseDto> findByCustomerId(Long id) {
        customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado."));
        return billRepository.findByCustomerId(id)
                .stream()
                .map(billEntity -> modelMapper.map(billEntity, BillResponseDto.class))
                .toList();
    }

    // Buscar faturamento por Metodo de pagamento
    @Transactional(readOnly = true)
    public List<BillResponseDto> findByPaymentMethod(PaymentMethod paymentMethod) {
        var bill = billRepository.findByPaymentMethod(paymentMethod);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("faturas com Metodo de Pagamento: '" + paymentMethod + "' Não encontrado.");
        }
        return bill.stream()
                .map(billEntity -> modelMapper.map(billEntity, BillResponseDto.class))
                .toList();
    }

    // Buscar faturamento por Status
    @Transactional(readOnly = true)
    public List<BillResponseDto> findByStatus(BillingStatus status) {
        var bill = billRepository.findByStatus(status);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("faturas com Status: '" + status + "' Não encontrada.");
        }
        return bill.stream()
                .map(billEntity -> modelMapper.map(billEntity, BillResponseDto.class))
                .toList();
    }

    // Buscar faturamento em mes e ano
    @Transactional(readOnly = true)
    public List<BillResponseDto> findByMonthAndYear(Long month, Long year) {
        var bill = billRepository.findByMonthAndYear(month, year);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura do mês: '" + month + " de " + year + "' .");
        }
        return bill.stream()
                .map(billEntity -> modelMapper.map(billEntity, BillResponseDto.class))
                .toList();
    }

    // Criar faturamento pelo id da pessoa
    @Transactional
    public BillRequestDto create(Long id, BillRequestDto dto) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente nao encontrado."));
        var bill = new BillEntity();

        // vencimento 30 dias depois, após a criação
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusMonths(1);

        bill.setDueDate(dueDate);
        bill.setAmount(dto.getAmount());
        bill.setPaymentDate(null);
        bill.setStatus(BillingStatus.PENDING);
        bill.setPaymentMethod(null);
        bill.setCustomer(customerEntity);

        bill.setCustomer(customerEntity);
        billRepository.save(bill);
        return modelMapper.map(bill, BillRequestDto.class);
    }

    // Atualiza Dados do faturamento
    @Transactional
    public BillRequestDto update(Long id, BillRequestDto dto) {
        BillEntity bill = billRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Nenhuma fatura com Id: '" + id + " não encontrado"));
        bill.setDueDate(dto.getDueDate());
        bill.setAmount(dto.getAmount());
        bill.setPaymentDate(dto.getPaymentDate());
        bill.setPaymentMethod(dto.getPaymentMethod());
        bill.setStatus(dto.getStatus());

        billRepository.save(bill);
        return modelMapper.map(bill, BillRequestDto.class);
    }

    // Atualizar Dados Parcialmente (Status)
    @Transactional
    public BillRequestDto partialUpdate(Long id, BillRequestDto dto) {
        var bill = billRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Nenhuma fatura com Id: '" + id + " não encontrado"));

        bill.setStatus(dto.getStatus());

        // Se a fatura for paga, gerar nova fatura
        if (bill.getStatus() == BillingStatus.PAID) {
            nextBillsService.generationNextBills(bill);
        }
        return modelMapper.map(bill, BillRequestDto.class);
    }

    // Deletar faturamento
    @Transactional
    public void delete(Long id) {
        billRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Nenhuma fatura com Id: '" + id + " não encontrado"));
        billRepository.deleteById(id);
    }
}
