package com.petshop.dto;

import com.petshop.entity.Agendamento;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

public class AgendamentoDTO {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotNull(message = "Data/hora é obrigatória")
        @Future(message = "Data/hora deve ser no futuro")
        private LocalDateTime dataHora;

        private String observacao;

        @NotNull(message = "ID do pet é obrigatório")
        private Long idPet;

        @NotNull(message = "ID do funcionário é obrigatório")
        private Long idFuncionario;

        @NotNull(message = "ID do serviço é obrigatório")
        private Long idServico;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long idAgendamento;
        private LocalDateTime dataHora;
        private Agendamento.Status status;
        private String observacao;
        private Long idPet;
        private String nomePet;
        private Long idFuncionario;
        private String nomeFuncionario;
        private Long idServico;
        private String nomeServico;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Cancelar {
        @NotBlank(message = "Motivo do cancelamento é obrigatório")
        private String motivo;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AtualizarStatus {
        @NotNull(message = "Status é obrigatório")
        private Agendamento.Status status;
    }
}
