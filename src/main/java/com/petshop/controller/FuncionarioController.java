package com.petshop.controller;

import com.petshop.dto.FuncionarioDTO;
import com.petshop.service.FuncionarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Funcionários", description = "CRUD de funcionários")
public class FuncionarioController {

    private final FuncionarioService service;

    @GetMapping
    @Operation(summary = "Lista todos os funcionários")
    public ResponseEntity<List<FuncionarioDTO.Response>> listar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String cargo) {
        if (cargo != null && !cargo.isBlank()) return ResponseEntity.ok(service.buscarPorCargo(cargo));
        if (nome != null && !nome.isBlank()) return ResponseEntity.ok(service.buscarPorNome(nome));
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca funcionário por ID")
    public ResponseEntity<FuncionarioDTO.Response> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Cadastra novo funcionário")
    public ResponseEntity<FuncionarioDTO.Response> criar(@Valid @RequestBody FuncionarioDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza funcionário")
    public ResponseEntity<FuncionarioDTO.Response> atualizar(
            @PathVariable Long id, @Valid @RequestBody FuncionarioDTO.Request dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @PatchMapping("/{id}/salario")
    @Operation(summary = "Atualiza apenas o salário do funcionário")
    public ResponseEntity<FuncionarioDTO.Response> atualizarSalario(
            @PathVariable Long id, @Valid @RequestBody FuncionarioDTO.AtualizarSalario dto) {
        return ResponseEntity.ok(service.atualizarSalario(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove funcionário")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
