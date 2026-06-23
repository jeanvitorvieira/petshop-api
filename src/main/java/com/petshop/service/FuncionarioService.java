package com.petshop.service;

import com.petshop.dto.FuncionarioDTO;
import com.petshop.entity.Funcionario;
import com.petshop.exception.BusinessException;
import com.petshop.exception.ResourceNotFoundException;
import com.petshop.repository.FuncionarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FuncionarioService {

    private final FuncionarioRepository repository;

    public List<FuncionarioDTO.Response> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public FuncionarioDTO.Response buscarPorId(Long id) {
        return toResponse(findOrThrow(id));
    }

    public List<FuncionarioDTO.Response> buscarPorCargo(String cargo) {
        return repository.findByCargoIgnoreCase(cargo).stream().map(this::toResponse).toList();
    }

    public List<FuncionarioDTO.Response> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome).stream().map(this::toResponse).toList();
    }

    @Transactional
    public FuncionarioDTO.Response criar(FuncionarioDTO.Request dto) {
        if (repository.existsByCpf(dto.getCpf())) {
            throw new BusinessException("O CPF " + dto.getCpf() + " já está cadastrado.");
        }
        Funcionario entity = Funcionario.builder()
                .nome(dto.getNome()).cpf(dto.getCpf()).cargo(dto.getCargo())
                .salario(dto.getSalario()).telefone(dto.getTelefone())
                .dataAdmissao(dto.getDataAdmissao()).build();
        return toResponse(repository.save(entity));
    }

    @Transactional
    public FuncionarioDTO.Response atualizar(Long id, FuncionarioDTO.Request dto) {
        Funcionario entity = findOrThrow(id);
        if (!entity.getCpf().equals(dto.getCpf()) && repository.existsByCpf(dto.getCpf())) {
            throw new BusinessException("O CPF informado já está em uso por outro funcionário.");
        }
        entity.setNome(dto.getNome()); entity.setCpf(dto.getCpf());
        entity.setCargo(dto.getCargo()); entity.setSalario(dto.getSalario());
        entity.setTelefone(dto.getTelefone()); entity.setDataAdmissao(dto.getDataAdmissao());
        return toResponse(repository.save(entity));
    }

    @Transactional
    public FuncionarioDTO.Response atualizarSalario(Long id, FuncionarioDTO.AtualizarSalario dto) {
        Funcionario entity = findOrThrow(id);
        entity.setSalario(dto.getNovoSalario());
        return toResponse(repository.save(entity));
    }

    @Transactional
    public void deletar(Long id) {
        findOrThrow(id);
        repository.deleteById(id);
    }

    private Funcionario findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado com o ID: " + id));
    }

    private FuncionarioDTO.Response toResponse(Funcionario f) {
        return FuncionarioDTO.Response.builder()
                .idFuncionario(f.getIdFuncionario()).nome(f.getNome()).cpf(f.getCpf())
                .cargo(f.getCargo()).salario(f.getSalario()).telefone(f.getTelefone())
                .dataAdmissao(f.getDataAdmissao()).build();
    }
}
