package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.payment.PaymentRequestDto;
import com.devdioge.valhallafinance.dto.payment.PaymentResponseDto;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.mapper.PaymentMapper;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BillRepository billRepository;
    private final PaymentMapper paymentMapper;

    // Cadastrar pagamento pelo Id da cobrança
    public PaymentResponseDto createPayment(PaymentRequestDto dto) {
        var bill = billRepository.findById(dto.billId())
                .orElseThrow(() -> new ElementNotFoundException("Cobrança não encontrada para o Id: '" + dto.billId()));
        var payment = paymentMapper.toEntity(dto);
        payment.setBill(bill);

        var saved = paymentRepository.save(payment);
        return paymentMapper.toResponse(saved);
    }

    // Buscar todos pagamentos
    public Page<PaymentResponseDto> findAll(Pageable pageable) {
        var payments = paymentRepository.findAll(pageable).map(paymentMapper::toResponse);
        if (payments.isEmpty()) {
            throw new ElementNotFoundException("Nenhuma fatura encontrada");
        }
        return payments;
    }

    // Buscar pagamento pelo Id
    public PaymentResponseDto findById(Long id) {
        var payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Pagamento não encontrado com Id: '" + id));
        return paymentMapper.toResponse(payment);
    }

    // Buscar pagamentos pelo valor
    public List<PaymentResponseDto> findByAmount(BigDecimal amount) {
        var payments =  paymentRepository.findByAmount(amount);
        if (payments.isEmpty()) {
            throw new ElementNotFoundException("Pagamentos não encotrados para o valor: '" + amount);
        }
        return paymentMapper.toResponseList(payments);
    }

    // Buscar por data de vencimento
    public List<PaymentResponseDto> findByPaymentDate(LocalDate paymentDate) {
        var payments =  paymentRepository.findByPaymentDate(paymentDate);
        if (payments.isEmpty()) {
            throw new ElementNotFoundException("Pagamentos não encotrados para a data: '" + paymentDate);
        }
        return paymentMapper.toResponseList(payments);
    }

    // Buscar pagamento por dia e mês
    public List<PaymentResponseDto> findByDayAndMonth(Integer day, Integer month) {
        var payments =  paymentRepository.findByDayAndMonth(day, month);
        if (payments.isEmpty()) {
            throw new ElementNotFoundException("Pagamentos não encotrados para dia: '" + day + " mês: '" + month);
        }
        return paymentMapper.toResponseList(payments);
    }

    // Buscar pagamentos pelo mes
    public List<PaymentResponseDto> findByMonth(Integer month) {
        var payments =  paymentRepository.findByMonth(month);
        if (payments.isEmpty()) {
            throw new ElementNotFoundException("Pagamentos não encotrados para mês: '" + month);
        }
        return paymentMapper.toResponseList(payments);
    }

    // Buscar pagamento pelo metodo de pagamento
    public List<PaymentResponseDto> findByPaymentMethod(PaymentMethod paymentMethod) {
        var payments =  paymentRepository.findByPaymentMethod(paymentMethod);
        if (payments.isEmpty()) {
            throw new ElementNotFoundException("Pagamentos não encotrados para metodo de pagamento: '" + paymentMethod);
        }
        return paymentMapper.toResponseList(payments);
    }

    // atualizar pagamento
    public PaymentResponseDto updatePayment(Long id, PaymentRequestDto dto) {
        var payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Pagamento não encontrado com Id: '" + id));
        paymentMapper.updatePayment(dto, payment);

        var saved = paymentRepository.save(payment);
        return paymentMapper.toResponse(saved);
    }

    // Deletar pagamento
    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)){
            throw new ElementNotFoundException("Pagamento não encontrado com Id: '" + id);
        }
        paymentRepository.deleteById(id);
    }
}
