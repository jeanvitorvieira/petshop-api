package com.petshop.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class HistoricoDTO {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotNull(message = "Data de atendimento é obrigatória")
        private LocalDateTime dataAtendimento;

        private String observacoes;

        @DecimalMin(value = "0.0", message = "Valor cobrado não pode ser negativo")
        private BigDecimal valorCobrado;

        @NotNull(message = "ID do agendamento é obrigatório")
        private Long idAgendamento;

        @NotNull(message = "ID do pet é obrigatório")
        private Long idPet;

        @NotNull(message = "ID do funcionário é obrigatório")
        private Long idFuncionario;

        @NotNull(message = "ID do serviço é obrigatório")
        private Long idServico;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long idHistorico;
        private LocalDateTime dataAtendimento;
        private String observacoes;
        private BigDecimal valorCobrado;
        private Long idAgendamento;
        private Long idPet;
        private String nomePet;
        private Long idFuncionario;
        private String nomeFuncionario;
        private Long idServico;
        private String nomeServico;
    }
}
