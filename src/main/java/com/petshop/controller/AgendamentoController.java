package com.petshop.controller;

import com.petshop.dto.AgendamentoDTO;
import com.petshop.entity.Agendamento;
import com.petshop.service.AgendamentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/agendamentos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Agendamentos", description = "CRUD e gestão de agendamentos")
public class AgendamentoController {

    private final AgendamentoService service;

    @GetMapping
    @Operation(summary = "Lista agendamentos (filtros: status, idPet, início/fim)")
    public ResponseEntity<List<AgendamentoDTO.Response>> listar(
            @RequestParam(required = false) Agendamento.Status status,
            @RequestParam(required = false) Long idPet,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim) {
        if (status != null) return ResponseEntity.ok(service.buscarPorStatus(status));
        if (idPet != null) return ResponseEntity.ok(service.buscarPorPet(idPet));
        if (inicio != null && fim != null) return ResponseEntity.ok(service.buscarPorPeriodo(inicio, fim));
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca agendamento por ID")
    public ResponseEntity<AgendamentoDTO.Response> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Cria novo agendamento")
    public ResponseEntity<AgendamentoDTO.Response> criar(@Valid @RequestBody AgendamentoDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza agendamento (apenas status 'Agendado')")
    public ResponseEntity<AgendamentoDTO.Response> atualizar(
            @PathVariable Long id, @Valid @RequestBody AgendamentoDTO.Request dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualiza status do agendamento")
    public ResponseEntity<AgendamentoDTO.Response> atualizarStatus(
            @PathVariable Long id, @Valid @RequestBody AgendamentoDTO.AtualizarStatus dto) {
        return ResponseEntity.ok(service.atualizarStatus(id, dto));
    }

    @PatchMapping("/{id}/cancelar")
    @Operation(summary = "Cancela um agendamento informando o motivo")
    public ResponseEntity<AgendamentoDTO.Response> cancelar(
            @PathVariable Long id, @Valid @RequestBody AgendamentoDTO.Cancelar dto) {
        return ResponseEntity.ok(service.cancelar(id, dto));
    }


}
