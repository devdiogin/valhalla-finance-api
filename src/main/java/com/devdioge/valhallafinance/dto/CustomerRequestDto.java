package com.devdioge.valhallafinance.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.hibernate.validator.constraints.br.CPF;

import java.security.MessageDigest;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequestDto {
    @NotBlank(message = "Nome é obrigatório")
    private String name;
    @NotBlank(message = "Nome do responsável é obrigatório")
    private String legalRepresentative;
    @NotBlank(message = "Documento é obrigatório")
    @CPF(message = "CPF inválido")
    private String legalRepresentativeDocument;
    @NotBlank(message = "Telefone é obrigatório")
    @Pattern(regexp = "\\d{10,11}", message = "Deve conter entre 10 e 11 números")
    private String phone;
    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail inválido")
    private String email;
    private Boolean active = true;
}
