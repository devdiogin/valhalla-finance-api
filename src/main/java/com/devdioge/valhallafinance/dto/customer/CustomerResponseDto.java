package com.devdioge.valhallafinance.dto.customer;

import com.devdioge.valhallafinance.dto.bill.BillSummaryDto;

import java.time.LocalDate;
import java.util.List;

public record CustomerResponseDto(Long id,
                                  String name,
                                  LocalDate dateOfBirth,
                                  String legalRepresentative,
                                  String legalRepresentativeDocument,
                                  String phone,
                                  String email,
                                  Boolean active,
                                  List<BillSummaryDto> bill) {
}
