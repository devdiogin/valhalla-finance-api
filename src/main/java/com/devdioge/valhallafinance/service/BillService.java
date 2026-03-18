package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import org.modelmapper.ModelMapper;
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

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private NextBillsService nextBillsService;

    // Construtor para Pasta de Test
    public BillService(BillRepository billRepository, CustomerRepository customerRepository, ModelMapper modelMapper) {
        this.billRepository = billRepository;
        this.customerRepository = customerRepository;
        this.modelMapper = modelMapper;
    }

    // Buscar todos faturamentos
    @Transactional(readOnly = true)
    public List<BillDto> findAll() {
        List<BillEntity> result = billRepository.findAll();
        if (result.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada");
        }
        return result.stream()
                .map(billEntity -> modelMapper.map(billEntity, BillDto.class))
                .toList();
    }

    // Buscar todos faturamento pelo Id do Cliente
    @Transactional(readOnly = true)
    public List<BillDto> findByCustomerId(Long id) {
        customerRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado."));
        return billRepository.findByCustomerId(id)
                .stream()
                .map(billEntity -> modelMapper.map(billEntity, BillDto.class))
                .toList();
    }

    // Buscar faturamento por Metodo de pagamento
    @Transactional(readOnly = true)
    public List<BillDto> findByPaymentMethod(PaymentMethod paymentMethod) {
        var bill = billRepository.findByPaymentMethod(paymentMethod);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("faturas com Metodo de Pagamento: '" + paymentMethod + "' Não encontrado.");
        }
        return bill.stream()
                .map(billEntity -> modelMapper.map(billEntity, BillDto.class))
                .toList();
    }

    // Buscar faturamento por Status
    @Transactional(readOnly = true)
    public List<BillDto> findByStatus(BillingStatus status) {
        var bill = billRepository.findByStatus(status);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("faturas com Status: '" + status + "' Não encontrada.");
        }
        return bill.stream()
                .map(billEntity -> modelMapper.map(billEntity, BillDto.class))
                .toList();
    }

    // Buscar faturamento em mes e ano
    @Transactional(readOnly = true)
    public List<BillDto> findByMonthAndYear(Long month, Long year) {
        var bill = billRepository.findByMonthAndYear(month, year);
        if (bill.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura do mês: '" + month + " de " + year + "' .");
        }
        return bill.stream()
                .map(billEntity -> modelMapper.map(billEntity, BillDto.class))
                .toList();
    }

    // Criar faturamento pelo id da pessoa
    @Transactional
    public BillDto create(Long id, BillDto dto) {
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
        return modelMapper.map(bill, BillDto.class);
    }

    // Atualiza Dados do faturamento
    @Transactional
    public BillDto update(Long id, BillDto dto) {
        BillEntity bill = billRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Nenhuma fatura com Id: '" + id + " não encontrado"));
        bill.setDueDate(dto.getDueDate());
        bill.setAmount(dto.getAmount());
        bill.setPaymentDate(dto.getPaymentDate());
        bill.setPaymentMethod(dto.getPaymentMethod());
        bill.setStatus(dto.getStatus());

        billRepository.save(bill);
        return modelMapper.map(bill, BillDto.class);
    }

    // Atualizar Dados Parcialmente (Status)
    @Transactional
    public BillDto partialUpdate(Long id, BillDto dto) {
        var bill = billRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Nenhuma fatura com Id: '" + id + " não encontrado"));
        bill.setStatus(dto.getStatus());
        // Se a fatura for paga, gerar nova fatura
        if (bill.getStatus() == BillingStatus.PAID) {
            nextBillsService.generationNextBills(bill);
        }
        return modelMapper.map(bill, BillDto.class);
    }

    // Deletar faturamento
    @Transactional
    public void delete(Long id) {
        if (!billRepository.existsById(id)) {
            throw new ElementNotFoundException("Cliente com ID: '" + id + "' não encontrado.");
        }
        billRepository.deleteById(id);
    }
}
