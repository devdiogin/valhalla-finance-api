package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BillResponseDto {
    private Long id;
    private LocalDate dueDate;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private BillingStatus status;
    private PaymentMethod paymentMethod;
    private Long customerId;
}
