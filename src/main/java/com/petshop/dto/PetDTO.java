package com.petshop.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PetDTO {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotBlank(message = "Nome é obrigatório")
        @Size(max = 60)
        private String nome;

        @NotBlank(message = "Espécie é obrigatória")
        @Size(max = 40)
        private String especie;

        @Size(max = 60)
        private String raca;

        private LocalDate dataNascimento;

        @DecimalMin(value = "0.0", inclusive = false, message = "Peso deve ser positivo")
        private BigDecimal peso;

        @NotNull(message = "ID do cliente é obrigatório")
        private Long idCliente;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long idPet;
        private String nome;
        private String especie;
        private String raca;
        private LocalDate dataNascimento;
        private BigDecimal peso;
        private Long idCliente;
        private String nomeCliente;
    }
}
