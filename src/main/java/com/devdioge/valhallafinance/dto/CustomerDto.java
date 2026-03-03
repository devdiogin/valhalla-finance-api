package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.entity.BillEntity;

import java.util.List;

public record CustomerDto(Long id, String name, String legalRepresentative, String legalRepresentativeDocument,
                          String phone, String email, List<BillEntity> billings) {
}
