package com.devdioge.valhallafinance.dto;

import com.devdioge.valhallafinance.entity.BillEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record CustomerDto(Long id,
                          @NotBlank(message = "Nome é obrigatório")
                          String name,
                          @NotBlank(message = "Nome do responsável é obrigatório")
                          String legalRepresentative,
                          @NotBlank(message = "Documento é obrigatório")
                          String legalRepresentativeDocument,
                          @NotBlank(message = "Telefone é obrigatório")
                          String phone,
                          @Email(message = "E-mail inválido")
                          String email, List<BillEntity> billings) {
}
