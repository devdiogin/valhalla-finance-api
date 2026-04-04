package com.devdioge.valhallafinance.mapper;

import com.devdioge.valhallafinance.dto.bill.BillRequestDto;
import com.devdioge.valhallafinance.dto.bill.BillResponseDto;
import com.devdioge.valhallafinance.dto.bill.BillSummaryDto;
import com.devdioge.valhallafinance.model.BillEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = CustomerMapper.class)
public interface BillMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "payments", ignore = true)
    BillEntity toEntity(BillRequestDto dto);

    BillResponseDto toResponse(BillEntity bill);

    List<BillResponseDto> toResponseList(List<BillEntity> billings);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "payments", ignore = true)
    void updateBill(BillRequestDto dto, @MappingTarget BillEntity bill);

    BillSummaryDto toSummary(BillEntity bill);


}
