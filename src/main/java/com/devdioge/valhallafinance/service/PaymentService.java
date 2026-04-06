package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.payment.PaymentRequestDto;
import com.devdioge.valhallafinance.dto.payment.PaymentResponseDto;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.mapper.PaymentMapper;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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


}
