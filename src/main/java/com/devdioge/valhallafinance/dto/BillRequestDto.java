package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados para criação/atualização de fatura")
public class BillRequestDto {
    @Schema(description = "Data de vencimento", example = "2026-04-10")
    private LocalDate dueDate;

    @Schema(description = "Valor da fatura", example = "250.00")
    @NotNull
    @Positive(message = "O valor deve ser positivo")
    private BigDecimal amount;

    @Schema(description = "Data de pagamento", example = "2026-04-08")
    private LocalDate paymentDate;

    @Schema(description = "Status da fatura", example = "PENDING")
    private BillingStatus status;

    @Schema(description = "Método de pagamento", example = "CREDIT_CARD")
    private PaymentMethod paymentMethod;
}
