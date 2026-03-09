package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BillDto(Long id,
                      @NotNull(message = "Data de vecimento é obrigatória")
                      LocalDate dueDate,
                      @NotNull
                      @Positive(message = "O valor deve ser positivo")
                      BigDecimal amount,
                      LocalDate paymentDate,
                      BillingStatus status,
                      PaymentMethod paymentMethod) {
}
