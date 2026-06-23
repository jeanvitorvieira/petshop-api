package com.petshop.controller;

import com.petshop.dto.ServicoDTO;
import com.petshop.service.ServicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Serviços", description = "CRUD de serviços do petshop")
public class ServicoController {

    private final ServicoService service;

    @GetMapping
    @Operation(summary = "Lista todos os serviços")
    public ResponseEntity<List<ServicoDTO.Response>> listar(
            @RequestParam(required = false) String nome) {
        if (nome != null && !nome.isBlank()) return ResponseEntity.ok(service.buscarPorNome(nome));
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca serviço por ID")
    public ResponseEntity<ServicoDTO.Response> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Cadastra novo serviço")
    public ResponseEntity<ServicoDTO.Response> criar(@Valid @RequestBody ServicoDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza serviço")
    public ResponseEntity<ServicoDTO.Response> atualizar(
            @PathVariable Long id, @Valid @RequestBody ServicoDTO.Request dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove serviço")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
