package com.devdioge.valhallafinance.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.br.CPF;

import java.util.List;

public record CustomerDto(Long id,
                          @NotBlank(message = "Nome é obrigatório")
                          String name,
                          @NotBlank(message = "Nome do responsável é obrigatório")
                          String legalRepresentative,
                          @NotBlank(message = "Documento é obrigatório")
                          @CPF(message = "CPF inválido")
                          String legalRepresentativeDocument,
                          @NotBlank(message = "Telefone é obrigatório")
                          @Pattern(regexp = "\\d{10,11}")
                          String phone,
                          @NotBlank(message = "E-mail é obrigatório")
                          @Email(message = "E-mail inválido")
                          String email,
                          List<BillDto> billings) {
}
