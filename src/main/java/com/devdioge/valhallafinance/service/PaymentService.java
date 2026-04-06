package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.payment.PaymentRequestDto;
import com.devdioge.valhallafinance.dto.payment.PaymentResponseDto;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.mapper.PaymentMapper;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BillRepository billRepository;
    private final PaymentMapper paymentMapper;

    // Cadastrar pagamento pelo Id da cobrança
    public PaymentResponseDto createPayment(PaymentRequestDto dto) {
        var bill = billRepository.findById(dto.billId())
                .orElseThrow(() -> new ElementNotFoundException("Cobrança com Id: '" + dto.billId() + "' não encontrada"));
        var payment = paymentMapper.toEntity(dto);
        payment.setBill(bill);

        var saved = paymentRepository.save(payment);
        return paymentMapper.toResponse(saved);
    }

    // Buscar pagamento pelo Id
    public PaymentResponseDto findById(Long id) {
        var payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Pagamento com Id: '" + id + "' não encontrado"));
        return paymentMapper.toResponse(payment);
    }

    // Buscar pagamentos pelo valor
    public Page<PaymentResponseDto> findByAmount(BigDecimal amount, @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return paymentRepository.findByAmount(amount, pageable).map(paymentMapper::toResponse);
    }
}
