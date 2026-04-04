package com.devdioge.valhallafinance.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

@Schema(description = "Dados para criação/atualização de cliente")
public record CustomerRequestDto(@Schema(description = "Nome do Aluno", example = "Lucca")
                                 @NotBlank(message = "Nome é obrigatório")
                                 String name,

                                 @Schema(description = "Data de nascimento", example = "2007-04-30")
                                 LocalDate dateOfBirth,

                                 @Schema(description = "Nome do Responsável", example = "Willy di Rita")
                                 @NotBlank(message = "Nome do responsável é obrigatório")
                                 String legalRepresentative,

                                 @Schema(description = "CPF do Responsável", example = "123.456.789-10")
                                 @NotBlank(message = "Documento é obrigatório")
                                 @CPF(message = "CPF inválido")
                                 String legalRepresentativeDocument,

                                 @Schema(description = "Telefone do Responsável", example = "3499123456")
                                 @NotBlank(message = "Telefone é obrigatório")
                                 @Pattern(regexp = "\\d{10,11}", message = "Deve conter entre 10 e 11 números")
                                 String phone,

                                 @Schema(description = "E-mail do Responsável", example = "willy@valhalla.com")
                                 @NotBlank(message = "E-mail é obrigatório")
                                 @Email(message = "E-mail inválido")
                                 String email,

                                 @Schema(description = "Cliente está ativo", example = "true")
                                 Boolean active) {
}
