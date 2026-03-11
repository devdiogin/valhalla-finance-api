package com.devdioge.valhallafinance.mapper;

import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.entity.CustomerEntity;

public class CustomerMapper {

    public static CustomerDto toDto(CustomerEntity entity) {
        return new CustomerDto(
                entity.getId(),
                entity.getName(),
                entity.getLegalRepresentative(),
                entity.getLegalRepresentativeDocument(),
                entity.getPhone(),
                entity.getEmail(),
                entity.getBillings()
                        .stream()
                        .map(BillMapper::toDto).toList()
        );
    }

    // Usado no metodo POST
    public static CustomerEntity toEntity(CustomerDto dto) {
        var entity = new CustomerEntity();
        entity.setName(dto.name());
        entity.setLegalRepresentative(dto.legalRepresentative());
        entity.setLegalRepresentativeDocument(dto.legalRepresentativeDocument());
        entity.setPhone(dto.phone());
        entity.setEmail(dto.email());

        return entity;
    }
}
