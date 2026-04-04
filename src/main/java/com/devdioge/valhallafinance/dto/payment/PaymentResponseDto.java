package com.devdioge.valhallafinance.dto.payment;

import com.devdioge.valhallafinance.dto.bill.BillSummaryDto;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PaymentResponseDto(Long id,
                                 BigDecimal amount,
                                 LocalDate paymentDate,
                                 PaymentMethod paymentMethod,
                                 BillSummaryDto bill) {
}
