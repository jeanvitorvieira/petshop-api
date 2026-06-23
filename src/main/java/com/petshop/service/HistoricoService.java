package com.petshop.service;

import com.petshop.dto.HistoricoDTO;
import com.petshop.entity.*;
import com.petshop.exception.ResourceNotFoundException;
import com.petshop.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class HistoricoService {

    private final HistoricoRepository repository;
    private final AgendamentoRepository agendamentoRepository;
    private final PetRepository petRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final ServicoRepository servicoRepository;

    public List<HistoricoDTO.Response> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public HistoricoDTO.Response buscarPorId(Long id) {
        return toResponse(findOrThrow(id));
    }

    public List<HistoricoDTO.Response> buscarPorPet(Long idPet) {
        return repository.findByPetIdPet(idPet).stream().map(this::toResponse).toList();
    }

    public List<HistoricoDTO.Response> buscarPorFuncionario(Long idFuncionario) {
        return repository.findByFuncionarioIdFuncionario(idFuncionario).stream().map(this::toResponse).toList();
    }

    public BigDecimal totalGastoPorCliente(Long idCliente) {
        return repository.totalGastoPorCliente(idCliente);
    }

    @Transactional
    public HistoricoDTO.Response criar(HistoricoDTO.Request dto) {
        Agendamento agendamento = agendamentoRepository.findById(dto.getIdAgendamento())
                .orElseThrow(() -> new ResourceNotFoundException("Agendamento não encontrado com o ID: " + dto.getIdAgendamento() + " para vincular ao histórico."));
        Pet pet = petRepository.findById(dto.getIdPet())
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado com o ID: " + dto.getIdPet() + " para vincular ao histórico."));
        Funcionario funcionario = funcionarioRepository.findById(dto.getIdFuncionario())
                .orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado com o ID: " + dto.getIdFuncionario() + " para vincular ao histórico."));
        Servico servico = servicoRepository.findById(dto.getIdServico())
                .orElseThrow(() -> new ResourceNotFoundException("Serviço não encontrado com o ID: " + dto.getIdServico() + " para vincular ao histórico."));

        Historico entity = Historico.builder()
                .dataAtendimento(dto.getDataAtendimento()).observacoes(dto.getObservacoes())
                .valorCobrado(dto.getValorCobrado()).agendamento(agendamento)
                .pet(pet).funcionario(funcionario).servico(servico).build();
        return toResponse(repository.save(entity));
    }

    private Historico findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Histórico não encontrado com o ID: " + id));
    }

    private HistoricoDTO.Response toResponse(Historico h) {
        return HistoricoDTO.Response.builder()
                .idHistorico(h.getIdHistorico()).dataAtendimento(h.getDataAtendimento())
                .observacoes(h.getObservacoes()).valorCobrado(h.getValorCobrado())
                .idAgendamento(h.getAgendamento().getIdAgendamento())
                .idPet(h.getPet().getIdPet()).nomePet(h.getPet().getNome())
                .idFuncionario(h.getFuncionario().getIdFuncionario())
                .nomeFuncionario(h.getFuncionario().getNome())
                .idServico(h.getServico().getIdServico()).nomeServico(h.getServico().getNome())
                .build();
    }
}
