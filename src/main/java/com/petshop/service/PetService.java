package com.petshop.service;

import com.petshop.dto.PetDTO;
import com.petshop.entity.Cliente;
import com.petshop.entity.Pet;
import com.petshop.exception.ResourceNotFoundException;
import com.petshop.repository.ClienteRepository;
import com.petshop.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PetService {

    private final PetRepository repository;
    private final ClienteRepository clienteRepository;

    public List<PetDTO.Response> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public PetDTO.Response buscarPorId(Long id) {
        return toResponse(findOrThrow(id));
    }

    public List<PetDTO.Response> buscarPorCliente(Long idCliente) {
        return repository.findByClienteIdCliente(idCliente).stream().map(this::toResponse).toList();
    }

    public List<PetDTO.Response> buscarPorEspecie(String especie) {
        return repository.findByEspecieIgnoreCase(especie).stream().map(this::toResponse).toList();
    }

    @Transactional
    public PetDTO.Response criar(PetDTO.Request dto) {
        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado: id=" + dto.getIdCliente()));
        Pet entity = Pet.builder()
                .nome(dto.getNome()).especie(dto.getEspecie()).raca(dto.getRaca())
                .dataNascimento(dto.getDataNascimento()).peso(dto.getPeso())
                .cliente(cliente).build();
        return toResponse(repository.save(entity));
    }

    @Transactional
    public PetDTO.Response atualizar(Long id, PetDTO.Request dto) {
        Pet entity = findOrThrow(id);
        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado: id=" + dto.getIdCliente()));
        entity.setNome(dto.getNome()); entity.setEspecie(dto.getEspecie());
        entity.setRaca(dto.getRaca()); entity.setDataNascimento(dto.getDataNascimento());
        entity.setPeso(dto.getPeso()); entity.setCliente(cliente);
        return toResponse(repository.save(entity));
    }

    @Transactional
    public void deletar(Long id) {
        findOrThrow(id);
        repository.deleteById(id);
    }

    private Pet findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado: id=" + id));
    }

    public PetDTO.Response toResponse(Pet p) {
        return PetDTO.Response.builder()
                .idPet(p.getIdPet()).nome(p.getNome()).especie(p.getEspecie())
                .raca(p.getRaca()).dataNascimento(p.getDataNascimento()).peso(p.getPeso())
                .idCliente(p.getCliente().getIdCliente()).nomeCliente(p.getCliente().getNome())
                .build();
    }
}
