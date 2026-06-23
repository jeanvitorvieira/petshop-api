package com.petshop.service;

import com.petshop.dto.AgendamentoDTO;
import com.petshop.entity.*;
import com.petshop.exception.BusinessException;
import com.petshop.exception.ResourceNotFoundException;
import com.petshop.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AgendamentoService {

    private final AgendamentoRepository repository;
    private final PetRepository petRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final ServicoRepository servicoRepository;

    public List<AgendamentoDTO.Response> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public AgendamentoDTO.Response buscarPorId(Long id) {
        return toResponse(findOrThrow(id));
    }

    public List<AgendamentoDTO.Response> buscarPorStatus(Agendamento.Status status) {
        return repository.findByStatus(status).stream().map(this::toResponse).toList();
    }

    public List<AgendamentoDTO.Response> buscarPorPet(Long idPet) {
        return repository.findByPetIdPet(idPet).stream().map(this::toResponse).toList();
    }

    public List<AgendamentoDTO.Response> buscarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        return repository.findByDataHoraBetween(inicio, fim).stream().map(this::toResponse).toList();
    }

    @Transactional
    public AgendamentoDTO.Response criar(AgendamentoDTO.Request dto) {
        Pet pet = petRepository.findById(dto.getIdPet())
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado com o ID: " + dto.getIdPet()));
        Funcionario funcionario = funcionarioRepository.findById(dto.getIdFuncionario())
                .orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado com o ID: " + dto.getIdFuncionario()));
        Servico servico = servicoRepository.findById(dto.getIdServico())
                .orElseThrow(() -> new ResourceNotFoundException("Serviço não encontrado com o ID: " + dto.getIdServico()));

        Agendamento entity = Agendamento.builder()
                .dataHora(dto.getDataHora()).status(Agendamento.Status.Agendado)
                .observacao(dto.getObservacao()).pet(pet)
                .funcionario(funcionario).servico(servico).build();
        return toResponse(repository.save(entity));
    }

    @Transactional
    public AgendamentoDTO.Response atualizarStatus(Long id, AgendamentoDTO.AtualizarStatus dto) {
        Agendamento entity = findOrThrow(id);
        if (entity.getStatus() == Agendamento.Status.Cancelado) {
            throw new BusinessException("Não é possível alterar o status de um agendamento que já foi cancelado.");
        }
        entity.setStatus(dto.getStatus());
        return toResponse(repository.save(entity));
    }

    @Transactional
    public AgendamentoDTO.Response cancelar(Long id, AgendamentoDTO.Cancelar dto) {
        Agendamento entity = findOrThrow(id);
        if (entity.getStatus() == Agendamento.Status.Concluido) {
            throw new BusinessException("Não é possível cancelar um agendamento que já foi concluído.");
        }
        if (entity.getStatus() == Agendamento.Status.Cancelado) {
            throw new BusinessException("O agendamento já se encontra cancelado.");
        }
        String obs = (entity.getObservacao() != null ? entity.getObservacao() : "")
                + " | Motivo: " + dto.getMotivo();
        entity.setObservacao(obs.trim());
        entity.setStatus(Agendamento.Status.Cancelado);
        return toResponse(repository.save(entity));
    }

    @Transactional
    public AgendamentoDTO.Response atualizar(Long id, AgendamentoDTO.Request dto) {
        Agendamento entity = findOrThrow(id);
        if (entity.getStatus() != Agendamento.Status.Agendado) {
            throw new BusinessException("A edição de agendamentos é permitida apenas para aqueles com status 'Agendado'.");
        }
        Pet pet = petRepository.findById(dto.getIdPet())
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado com o ID: " + dto.getIdPet()));
        Funcionario funcionario = funcionarioRepository.findById(dto.getIdFuncionario())
                .orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado com o ID: " + dto.getIdFuncionario()));
        Servico servico = servicoRepository.findById(dto.getIdServico())
                .orElseThrow(() -> new ResourceNotFoundException("Serviço não encontrado com o ID: " + dto.getIdServico()));

        entity.setDataHora(dto.getDataHora()); entity.setObservacao(dto.getObservacao());
        entity.setPet(pet); entity.setFuncionario(funcionario); entity.setServico(servico);
        return toResponse(repository.save(entity));
    }



    private Agendamento findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agendamento não encontrado com o ID: " + id));
    }

    private AgendamentoDTO.Response toResponse(Agendamento a) {
        return AgendamentoDTO.Response.builder()
                .idAgendamento(a.getIdAgendamento()).dataHora(a.getDataHora())
                .status(a.getStatus()).observacao(a.getObservacao())
                .idPet(a.getPet().getIdPet()).nomePet(a.getPet().getNome())
                .idFuncionario(a.getFuncionario().getIdFuncionario())
                .nomeFuncionario(a.getFuncionario().getNome())
                .idServico(a.getServico().getIdServico()).nomeServico(a.getServico().getNome())
                .build();
    }
}
