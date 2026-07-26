package com.jonatas.lista_consulta.services;

import com.jonatas.lista_consulta.dto.ClientDTO;
import com.jonatas.lista_consulta.entities.Client;
import com.jonatas.lista_consulta.repositories.ClientRepository;
import com.jonatas.lista_consulta.services.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

    @Autowired
    private ClientRepository repository;

    @Transactional
    public ClientDTO findById(Long id) {
        Client client = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso não encontrado"));
        return  new ClientDTO(client);
    }

    @Transactional
    public Page<ClientDTO> findAll(Pageable pageable) {
        Page<Client> result = repository.findAll(pageable);
        return result.map(x -> new ClientDTO(x));
    }
    @Transactional
    public ClientDTO insert(ClientDTO dto) {
        Client client = new Client();
       copyDtoToEntity(dto, client);
       client = repository.save(client);
       return new ClientDTO(client);
    }
    @Transactional
    public ClientDTO update(Long id, ClientDTO dto) {
        Client client = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso não encontrado"));
        copyDtoToEntity(dto, client);
        client = repository.save(client);
        return new ClientDTO(client);
    }
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não encontrado");
        }
        repository.deleteById(id);
    }

    private void copyDtoToEntity(ClientDTO dto, Client entity) {
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.getBirthDate());
        entity.setChildren(dto.getChildren());
    }

}
