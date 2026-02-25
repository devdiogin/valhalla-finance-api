package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.entity.BillingStatus;
import com.devdioge.valhallafinance.entity.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BillDto(Long id, LocalDate duoDate, BigDecimal amount, LocalDate paymentDate, BillingStatus status, PaymentMethod paymentMethod) {
}
