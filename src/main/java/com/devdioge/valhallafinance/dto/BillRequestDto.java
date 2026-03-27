package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BillRequestDto {
    private LocalDate dueDate;
    @NotNull
    @Positive(message = "O valor deve ser positivo")
    private BigDecimal amount;
    private LocalDate paymentDate;
    private BillingStatus status;
    private PaymentMethod paymentMethod;
}
