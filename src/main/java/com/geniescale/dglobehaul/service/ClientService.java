package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.ClientDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.ClientMapper;
import com.geniescale.dglobehaul.model.Client;
import com.geniescale.dglobehaul.repository.ClientRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientService(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientMapper = clientMapper;
        this.clientRepository = clientRepository;
    }

    public ClientDTO save(ClientDTO clientDTO) {
        Client client = clientRepository.save(clientMapper.toEntity(clientDTO));
        return clientMapper.toDto(client);
    }

    public ClientDTO findById(Integer id) {
        Optional<Client> client = clientRepository.findById(id);
        if (!client.isPresent()) {
            throw new EntityNotFoundException("Client not found");
        }
        return clientMapper.toDto(client.get());
    }

    public ClientDTO update(ClientDTO clientDTO) {
        Optional<Client> client = clientRepository.findById(clientDTO.getId());
        if (!client.isPresent()) {
            throw new EntityNotFoundException("Client not found");
        }
        Client clientToUpdate = clientMapper.toEntity(clientDTO);
        return clientMapper.toDto(clientRepository.save(clientToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Client> client = clientRepository.findById(id);
        if (!client.isPresent()) {
            throw new EntityNotFoundException("Client not found");
        }
        clientRepository.delete(client.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<ClientDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Client> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Client> page = clientRepository.findAll(spec, pageable);
        return page.map(clientMapper::toDto);
    }

    public List<ClientDTO> findAll() {
        return clientMapper.toDtos(clientRepository.findAll());
    }
}
