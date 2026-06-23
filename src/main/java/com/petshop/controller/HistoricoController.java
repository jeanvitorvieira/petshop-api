package com.petshop.controller;

import com.petshop.dto.HistoricoDTO;
import com.petshop.service.HistoricoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/historicos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Histórico", description = "CRUD de histórico de atendimentos")
public class HistoricoController {

    private final HistoricoService service;

    @GetMapping
    @Operation(summary = "Lista históricos (filtros: idPet, idFuncionario)")
    public ResponseEntity<List<HistoricoDTO.Response>> listar(
            @RequestParam(required = false) Long idPet,
            @RequestParam(required = false) Long idFuncionario) {
        if (idPet != null) return ResponseEntity.ok(service.buscarPorPet(idPet));
        if (idFuncionario != null) return ResponseEntity.ok(service.buscarPorFuncionario(idFuncionario));
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca histórico por ID")
    public ResponseEntity<HistoricoDTO.Response> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/clientes/{idCliente}/total-gasto")
    @Operation(summary = "Retorna total gasto pelo cliente no petshop")
    public ResponseEntity<BigDecimal> totalGastoPorCliente(@PathVariable Long idCliente) {
        return ResponseEntity.ok(service.totalGastoPorCliente(idCliente));
    }

    @PostMapping
    @Operation(summary = "Registra novo histórico de atendimento")
    public ResponseEntity<HistoricoDTO.Response> criar(@Valid @RequestBody HistoricoDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }


}
