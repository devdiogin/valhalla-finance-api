package com.devdioge.valhallafinance.dto.payment;

import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Dados para criação/atualização de pagamentos")
public record PaymentRequestDto(@Schema(description = "Valor do pagamento", example = "250.0")
                                BigDecimal amount,

                                @Schema(description = "Data de pagamento", example = "2026-04-08")
                                LocalDate paymentDate,

                                @Schema(description = "Método de pagamento", example = "CREDIT_CARD")
                                PaymentMethod paymentMethod,

                                @Schema(description = "Id da fatura", example = "1")
                                Long billId) {
}
