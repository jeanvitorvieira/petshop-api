package com.petshop.controller;

import com.petshop.dto.PetDTO;
import com.petshop.service.PetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Pets", description = "CRUD de pets")
public class PetController {

    private final PetService service;

    @GetMapping
    @Operation(summary = "Lista todos os pets")
    public ResponseEntity<List<PetDTO.Response>> listar(
            @RequestParam(required = false) String especie,
            @RequestParam(required = false) Long idCliente) {
        if (idCliente != null) return ResponseEntity.ok(service.buscarPorCliente(idCliente));
        if (especie != null && !especie.isBlank()) return ResponseEntity.ok(service.buscarPorEspecie(especie));
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca pet por ID")
    public ResponseEntity<PetDTO.Response> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Cadastra novo pet")
    public ResponseEntity<PetDTO.Response> criar(@Valid @RequestBody PetDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza pet")
    public ResponseEntity<PetDTO.Response> atualizar(
            @PathVariable Long id, @Valid @RequestBody PetDTO.Request dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove pet")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
