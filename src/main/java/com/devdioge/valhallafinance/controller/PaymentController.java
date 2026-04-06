package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.payment.PaymentRequestDto;
import com.devdioge.valhallafinance.dto.payment.PaymentResponseDto;
import com.devdioge.valhallafinance.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
@Tag(name = "3 - Pagamentos", description = "Operações de Pagamento")
public class PaymentController {

    private final PaymentService paymentService;

    @Operation(summary = "Cadastrar pagamento pelo Id da cobrança")
    @ApiResponse(responseCode = "201", description = "Pagamento criado com sucesso!")
    @ApiResponse(responseCode = "404", description = "Cobrança não encontrada")
    @PostMapping
    public ResponseEntity<PaymentResponseDto> craeatePayment(@RequestBody @Valid PaymentRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.createPayment(dto));
    }

    @Operation(summary = "Buscar pagamento pelo Id")
    @ApiResponse(responseCode = "201", description = "Pagamento criado com sucesso!")
    @ApiResponse(responseCode = "404", description = "Cobrança não encontrada")
    @PostMapping
}
