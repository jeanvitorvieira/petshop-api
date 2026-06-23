package com.petshop.service;

import com.petshop.dto.ClienteDTO;
import com.petshop.dto.PetDTO;
import com.petshop.entity.Cliente;
import com.petshop.exception.BusinessException;
import com.petshop.exception.ResourceNotFoundException;
import com.petshop.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClienteService {

    private final ClienteRepository repository;

    public List<ClienteDTO.Response> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public ClienteDTO.Response buscarPorId(Long id) {
        return toResponse(findOrThrow(id));
    }

    public ClienteDTO.ComPets buscarComPets(Long id) {
        Cliente c = findOrThrow(id);
        List<PetDTO.Response> pets = c.getPets().stream()
                .map(p -> PetDTO.Response.builder()
                        .idPet(p.getIdPet())
                        .nome(p.getNome())
                        .especie(p.getEspecie())
                        .raca(p.getRaca())
                        .dataNascimento(p.getDataNascimento())
                        .peso(p.getPeso())
                        .idCliente(c.getIdCliente())
                        .nomeCliente(c.getNome())
                        .build())
                .toList();
        return ClienteDTO.ComPets.builder()
                .idCliente(c.getIdCliente()).nome(c.getNome()).cpf(c.getCpf())
                .telefone(c.getTelefone()).email(c.getEmail()).logradouro(c.getLogradouro())
                .cidade(c.getCidade()).estado(c.getEstado()).cep(c.getCep())
                .pets(pets).build();
    }

    public List<ClienteDTO.Response> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome).stream().map(this::toResponse).toList();
    }

    @Transactional
    public ClienteDTO.Response criar(ClienteDTO.Request dto) {
        if (repository.existsByCpf(dto.getCpf())) {
            throw new BusinessException("O CPF " + dto.getCpf() + " já está cadastrado.");
        }
        Cliente entity = Cliente.builder()
                .nome(dto.getNome()).cpf(dto.getCpf()).telefone(dto.getTelefone())
                .email(dto.getEmail()).logradouro(dto.getLogradouro())
                .cidade(dto.getCidade()).estado(dto.getEstado()).cep(dto.getCep())
                .build();
        return toResponse(repository.save(entity));
    }

    @Transactional
    public ClienteDTO.Response atualizar(Long id, ClienteDTO.Request dto) {
        Cliente entity = findOrThrow(id);
        if (!entity.getCpf().equals(dto.getCpf()) && repository.existsByCpf(dto.getCpf())) {
            throw new BusinessException("O CPF informado já está em uso por outro cliente.");
        }
        entity.setNome(dto.getNome()); entity.setCpf(dto.getCpf());
        entity.setTelefone(dto.getTelefone()); entity.setEmail(dto.getEmail());
        entity.setLogradouro(dto.getLogradouro()); entity.setCidade(dto.getCidade());
        entity.setEstado(dto.getEstado()); entity.setCep(dto.getCep());
        return toResponse(repository.save(entity));
    }

    @Transactional
    public void deletar(Long id) {
        findOrThrow(id);
        repository.deleteById(id);
    }

    private Cliente findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado com o ID: " + id));
    }

    private ClienteDTO.Response toResponse(Cliente c) {
        return ClienteDTO.Response.builder()
                .idCliente(c.getIdCliente()).nome(c.getNome()).cpf(c.getCpf())
                .telefone(c.getTelefone()).email(c.getEmail()).logradouro(c.getLogradouro())
                .cidade(c.getCidade()).estado(c.getEstado()).cep(c.getCep())
                .build();
    }
}
