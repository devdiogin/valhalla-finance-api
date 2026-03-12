package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillDto {
    private Long id;
    @NotNull(message = "Data de vecimento é obrigatória")
    private LocalDate dueDate;
    @NotNull
    @Positive(message = "O valor deve ser positivo")
    private BigDecimal amount;
    private LocalDate paymentDate;
    private BillingStatus status;
    private PaymentMethod paymentMethod;
}
