package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.ClientContractDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.ClientContractMapper;
import com.geniescale.dglobehaul.model.ClientContract;
import com.geniescale.dglobehaul.repository.ClientContractRepository;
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
public class ClientContractService {
    private final ClientContractRepository clientContractRepository;
    private final ClientContractMapper clientContractMapper;

    public ClientContractService(ClientContractRepository clientContractRepository, ClientContractMapper clientContractMapper) {
        this.clientContractMapper = clientContractMapper;
        this.clientContractRepository = clientContractRepository;
    }

    public ClientContractDTO save(ClientContractDTO clientContractDTO) {
        ClientContract clientContract = clientContractRepository.save(clientContractMapper.toEntity(clientContractDTO));
        return clientContractMapper.toDto(clientContract);
    }

    public ClientContractDTO findById(Integer id) {
        Optional<ClientContract> clientContract = clientContractRepository.findById(id);
        if (!clientContract.isPresent()) {
            throw new EntityNotFoundException("ClientContract not found");
        }
        return clientContractMapper.toDto(clientContract.get());
    }

    public ClientContractDTO update(ClientContractDTO clientContractDTO) {
        Optional<ClientContract> clientContract = clientContractRepository.findById(clientContractDTO.getId());
        if (!clientContract.isPresent()) {
            throw new EntityNotFoundException("ClientContract not found");
        }
        ClientContract clientContractToUpdate = clientContractMapper.toEntity(clientContractDTO);
        return clientContractMapper.toDto(clientContractRepository.save(clientContractToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<ClientContract> clientContract = clientContractRepository.findById(id);
        if (!clientContract.isPresent()) {
            throw new EntityNotFoundException("ClientContract not found");
        }
        clientContractRepository.delete(clientContract.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<ClientContractDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<ClientContract> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<ClientContract> page = clientContractRepository.findAll(spec, pageable);
        return page.map(clientContractMapper::toDto);
    }

    public List<ClientContractDTO> findAll() {
        return clientContractMapper.toDtos(clientContractRepository.findAll());
    }
}
