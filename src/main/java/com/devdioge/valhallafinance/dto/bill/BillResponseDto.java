package com.devdioge.valhallafinance.dto.bill;

import com.devdioge.valhallafinance.dto.customer.CustomerSummaryDto;
import com.devdioge.valhallafinance.dto.payment.PaymentSummaryDto;
import com.devdioge.valhallafinance.model.enums.BillingStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record BillResponseDto(Long id,
                              LocalDate dueDate,
                              BigDecimal amount,
                              BillingStatus status,
                              CustomerSummaryDto customer,
                              List<PaymentSummaryDto> payment
) {

}
