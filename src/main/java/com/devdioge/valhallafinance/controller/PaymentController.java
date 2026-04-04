package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.mapper.PaymentMapper;
import com.devdioge.valhallafinance.repository.PaymentRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
@Tag(name = "3 - Pagamentos", description = "Operações de Pagamento")
public class PaymentController {

    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
}
