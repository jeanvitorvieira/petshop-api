package com.petshop.repository;

import com.petshop.entity.Historico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface HistoricoRepository extends JpaRepository<Historico, Long> {
    List<Historico> findByPetIdPet(Long idPet);
    List<Historico> findByFuncionarioIdFuncionario(Long idFuncionario);
    List<Historico> findByServicoIdServico(Long idServico);

    @Query("SELECT COALESCE(SUM(h.valorCobrado), 0) FROM Historico h JOIN h.pet p WHERE p.cliente.idCliente = :idCliente")
    BigDecimal totalGastoPorCliente(@Param("idCliente") Long idCliente);
}
