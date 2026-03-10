package com.devdioge.valhallafinance.mapper;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.entity.CustomerEntity;

public class CustomerMapper {

    // Conversor Entity -> DTO
    public static CustomerDto toDto(CustomerEntity entity) {
        return new CustomerDto(
                entity.getId(),
                entity.getName(),
                entity.getLegalRepresentative(),
                entity.getLegalRepresentativeDocument(),
                entity.getPhone(),
                entity.getEmail(),
                entity.getBillings().stream()
                        .map(BillMapper::toDto).toList()
        );
    }
}
