package com.devdioge.valhallafinance.mapper;

import com.devdioge.valhallafinance.dto.customer.CustomerRequestDto;
import com.devdioge.valhallafinance.dto.customer.CustomerResponseDto;
import com.devdioge.valhallafinance.dto.customer.CustomerSummaryDto;
import com.devdioge.valhallafinance.model.CustomerEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "billings ", ignore = true)
    CustomerEntity toEntity(CustomerRequestDto dto);

    CustomerResponseDto toResponse(CustomerEntity customer);

    List<CustomerResponseDto> toResponseList(List<CustomerEntity> customers);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "billings", ignore = true)
    void updateCustomer(CustomerRequestDto dto, @MappingTarget CustomerEntity doctor);

    CustomerSummaryDto toSummary(CustomerEntity customer);
}
