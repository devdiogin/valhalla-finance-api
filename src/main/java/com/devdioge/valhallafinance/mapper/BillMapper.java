package com.devdioge.valhallafinance.mapper;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;

public class BillMapper {

    public static BillDto toDto(BillEntity entity) {
        return new BillDto(entity.getId(),
                entity.getDueDate(),
                entity.getAmount(),
                entity.getPaymentDate(),
                entity.getStatus(),
                entity.getPaymentMethod());
    }

    // Usado no metodo POST
    public static BillEntity toEntity(BillDto dto) {
        var entity = new BillEntity();
        entity.setDueDate(dto.dueDate());
        entity.setAmount(dto.amount());
        entity.setPaymentDate(dto.paymentDate());
        entity.setStatus(BillingStatus.PENDING);
        entity.setPaymentMethod(dto.paymentMethod());

        return entity;
    }
}
