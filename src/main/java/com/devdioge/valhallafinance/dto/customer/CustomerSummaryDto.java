package com.devdioge.valhallafinance.dto.customer;

import java.time.LocalDate;

public record CustomerSummaryDto(Long id,
                                 String name,
                                 LocalDate dateOfBirth,
                                 String legalRepresentative,
                                 String phone) {
}
