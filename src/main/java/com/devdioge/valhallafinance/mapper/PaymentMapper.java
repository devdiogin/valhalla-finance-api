package com.devdioge.valhallafinance.mapper;

import com.devdioge.valhallafinance.dto.payment.PaymentRequestDto;
import com.devdioge.valhallafinance.dto.payment.PaymentResponseDto;
import com.devdioge.valhallafinance.dto.payment.PaymentSummaryDto;
import com.devdioge.valhallafinance.model.PaymentEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = PaymentMapper.class)
public interface PaymentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "bill", ignore = true)
    PaymentEntity toEntity(PaymentRequestDto dto);

    PaymentResponseDto toResponse(PaymentEntity payment);

    List<PaymentResponseDto> toResponseList(List<PaymentEntity> payments);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "bill", ignore = true)
    void updatePayment(PaymentRequestDto dto, @MappingTarget PaymentEntity payment);

    PaymentSummaryDto toSummary(PaymentEntity payment);
}
