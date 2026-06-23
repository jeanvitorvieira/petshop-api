package com.petshop.repository;

import com.petshop.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findByClienteIdCliente(Long idCliente);
    List<Pet> findByEspecieIgnoreCase(String especie);
    List<Pet> findByNomeContainingIgnoreCase(String nome);
}
