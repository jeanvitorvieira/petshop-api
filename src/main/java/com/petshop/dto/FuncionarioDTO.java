package com.petshop.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class FuncionarioDTO {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotBlank(message = "Nome é obrigatório")
        @Size(max = 100)
        private String nome;

        @NotBlank(message = "CPF é obrigatório")
        @Size(min = 11, max = 11, message = "CPF deve ter 11 dígitos")
        @Pattern(regexp = "\\d{11}", message = "CPF deve conter apenas números")
        private String cpf;

        @NotBlank(message = "Cargo é obrigatório")
        @Size(max = 60)
        private String cargo;

        @DecimalMin(value = "0.01", message = "Salário deve ser maior que zero")
        private BigDecimal salario;

        @Size(max = 15)
        private String telefone;

        @NotNull(message = "Data de admissão é obrigatória")
        private LocalDate dataAdmissao;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long idFuncionario;
        private String nome;
        private String cpf;
        private String cargo;
        private BigDecimal salario;
        private String telefone;
        private LocalDate dataAdmissao;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AtualizarSalario {
        @NotNull(message = "Novo salário é obrigatório")
        @DecimalMin(value = "0.01", message = "Salário deve ser maior que zero")
        private BigDecimal novoSalario;
    }
}
