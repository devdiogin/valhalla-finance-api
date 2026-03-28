package com.devdioge.valhallafinance.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "Dados para criação/atualização de cliente")
public class CustomerRequestDto {

    @Schema(description = "Nome do Aluno", example = "Lucca")
    @NotBlank(message = "Nome é obrigatório")
    private String name;

    @Schema(description = "Nome do Responsável", example = "Willy di Rita")
    @NotBlank(message = "Nome do responsável é obrigatório")
    private String legalRepresentative;

    @Schema(description = "CPF do Responsável", example = "123.456.789-10")
    @NotBlank(message = "Documento é obrigatório")
    @CPF(message = "CPF inválido")
    private String legalRepresentativeDocument;

    @Schema(description = "Telefone do Responsável", example = "3499123456")
    @NotBlank(message = "Telefone é obrigatório")
    @Pattern(regexp = "\\d{10,11}", message = "Deve conter entre 10 e 11 números")
    private String phone;

    @Schema(description = "E-mail do Responsável", example = "willy@valhalla.com")
    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail inválido")
    private String email;
    private Boolean active = true;
}
