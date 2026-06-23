package com.petshop.dto;

import jakarta.validation.constraints.*;
import lombok.*;

public class ClienteDTO {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotBlank(message = "Nome é obrigatório")
        @Size(max = 100)
        private String nome;

        @NotBlank(message = "CPF é obrigatório")
        @Size(min = 11, max = 11, message = "CPF deve ter 11 dígitos")
        @Pattern(regexp = "\\d{11}", message = "CPF deve conter apenas números")
        private String cpf;

        @Size(max = 15)
        private String telefone;

        @Email(message = "E-mail inválido")
        @Size(max = 100)
        private String email;

        @Size(max = 150)
        private String logradouro;

        @Size(max = 80)
        private String cidade;

        @Size(min = 2, max = 2, message = "Estado deve ter 2 caracteres")
        private String estado;

        @Size(min = 8, max = 8, message = "CEP deve ter 8 dígitos")
        @Pattern(regexp = "\\d{8}", message = "CEP deve conter apenas números")
        private String cep;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long idCliente;
        private String nome;
        private String cpf;
        private String telefone;
        private String email;
        private String logradouro;
        private String cidade;
        private String estado;
        private String cep;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class ComPets {
        private Long idCliente;
        private String nome;
        private String cpf;
        private String telefone;
        private String email;
        private String logradouro;
        private String cidade;
        private String estado;
        private String cep;
        private java.util.List<PetDTO.Response> pets;
    }
}
