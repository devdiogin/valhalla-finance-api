package com.devdioge.valhallafinance.dto.bill;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BillSummaryDto(Long id,
                             LocalDate dueDate,
                             BigDecimal amount) {
}
