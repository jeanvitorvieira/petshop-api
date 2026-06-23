package com.petshop.service;

import com.petshop.dto.ServicoDTO;
import com.petshop.entity.Servico;
import com.petshop.exception.BusinessException;
import com.petshop.exception.ResourceNotFoundException;
import com.petshop.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ServicoService {

    private final ServicoRepository repository;

    public List<ServicoDTO.Response> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public ServicoDTO.Response buscarPorId(Long id) {
        return toResponse(findOrThrow(id));
    }

    public List<ServicoDTO.Response> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome).stream().map(this::toResponse).toList();
    }

    @Transactional
    public ServicoDTO.Response criar(ServicoDTO.Request dto) {
        validatePreco(dto.getPreco());
        Servico entity = Servico.builder()
                .nome(dto.getNome()).descricao(dto.getDescricao())
                .preco(dto.getPreco()).duracaoMinutos(dto.getDuracaoMinutos()).build();
        return toResponse(repository.save(entity));
    }

    @Transactional
    public ServicoDTO.Response atualizar(Long id, ServicoDTO.Request dto) {
        validatePreco(dto.getPreco());
        Servico entity = findOrThrow(id);
        entity.setNome(dto.getNome()); entity.setDescricao(dto.getDescricao());
        entity.setPreco(dto.getPreco()); entity.setDuracaoMinutos(dto.getDuracaoMinutos());
        return toResponse(repository.save(entity));
    }

    @Transactional
    public void deletar(Long id) {
        findOrThrow(id);
        repository.deleteById(id);
    }

    private void validatePreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("O preço do serviço deve ser um valor positivo e maior que zero.");
        }
    }

    private Servico findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Serviço não encontrado com o ID: " + id));
    }

    public ServicoDTO.Response toResponse(Servico s) {
        return ServicoDTO.Response.builder()
                .idServico(s.getIdServico()).nome(s.getNome()).descricao(s.getDescricao())
                .preco(s.getPreco()).duracaoMinutos(s.getDuracaoMinutos()).build();
    }
}
