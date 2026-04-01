package com.devdioge.valhallafinance.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponseDto {
    private Long id;
    private String name;
    private String legalRepresentative;
    private String legalRepresentativeDocument;
    private String phone;
    private String email;
    private Boolean active;
    private List<BillResponseDto> billings;
}
