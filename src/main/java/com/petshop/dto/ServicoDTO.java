package com.petshop.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

public class ServicoDTO {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotBlank(message = "Nome é obrigatório")
        @Size(max = 100)
        private String nome;

        private String descricao;

        @NotNull(message = "Preço é obrigatório")
        @DecimalMin(value = "0.01", message = "Preço deve ser maior que zero")
        private BigDecimal preco;

        @Min(value = 1, message = "Duração deve ser maior que zero")
        private Integer duracaoMinutos;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long idServico;
        private String nome;
        private String descricao;
        private BigDecimal preco;
        private Integer duracaoMinutos;
    }
}
