package com.devdioge.valhallafinance.mapper;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.BillEntity;

public class BillMapper {

    // Conversor Entity -> DTO
    public static BillDto toDto(BillEntity entity) {
        return new BillDto(entity.getId(),
                entity.getDueDate(),
                entity.getAmount(),
                entity.getPaymentDate(),
                entity.getStatus(),
                entity.getPaymentMethod());
    }
}
