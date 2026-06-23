package com.petshop.repository;

import com.petshop.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> findByPetIdPet(Long idPet);
    List<Agendamento> findByFuncionarioIdFuncionario(Long idFuncionario);
    List<Agendamento> findByStatus(Agendamento.Status status);
    List<Agendamento> findByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);
}
