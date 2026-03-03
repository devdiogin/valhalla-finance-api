package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BillDto(Long id, LocalDate dueDate, BigDecimal amount, LocalDate paymentDate, BillingStatus status, PaymentMethod paymentMethod) {
}
