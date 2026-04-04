package com.devdioge.valhallafinance.dto.bill;

import com.devdioge.valhallafinance.model.enums.BillingStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Dados para criação/atualização de fatura")
public record BillRequestDto(@Schema(description = "Data de vencimento", example = "2026-04-10")
                             LocalDate dueDate,

                             @Schema(description = "Valor da fatura", example = "250.00")
                             @NotNull
                             @Positive(message = "O valor deve ser positivo")
                             BigDecimal amount,

                             @Schema(description = "Status da fatura", example = "PENDING")
                             BillingStatus status,

                             @Schema(description = "Id do cliente", example = "1")
                             Long customerId
) {
}
