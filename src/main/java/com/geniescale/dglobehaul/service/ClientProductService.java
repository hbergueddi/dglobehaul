package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.ClientProductDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.ClientProductMapper;
import com.geniescale.dglobehaul.model.ClientProduct;
import com.geniescale.dglobehaul.repository.ClientProductRepository;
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
public class ClientProductService {
    private final ClientProductRepository clientProductRepository;
    private final ClientProductMapper clientProductMapper;

    public ClientProductService(ClientProductRepository clientProductRepository, ClientProductMapper clientProductMapper) {
        this.clientProductMapper = clientProductMapper;
        this.clientProductRepository = clientProductRepository;
    }

    public ClientProductDTO save(ClientProductDTO clientProductDTO) {
        ClientProduct clientProduct = clientProductRepository.save(clientProductMapper.toEntity(clientProductDTO));
        return clientProductMapper.toDto(clientProduct);
    }

    public ClientProductDTO findById(Integer id) {
        Optional<ClientProduct> clientProduct = clientProductRepository.findById(id);
        if (!clientProduct.isPresent()) {
            throw new EntityNotFoundException("ClientProduct not found");
        }
        return clientProductMapper.toDto(clientProduct.get());
    }

    public ClientProductDTO update(ClientProductDTO clientProductDTO) {
        Optional<ClientProduct> clientProduct = clientProductRepository.findById(clientProductDTO.getId());
        if (!clientProduct.isPresent()) {
            throw new EntityNotFoundException("ClientProduct not found");
        }
        ClientProduct clientProductToUpdate = clientProductMapper.toEntity(clientProductDTO);
        return clientProductMapper.toDto(clientProductRepository.save(clientProductToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<ClientProduct> clientProduct = clientProductRepository.findById(id);
        if (!clientProduct.isPresent()) {
            throw new EntityNotFoundException("ClientProduct not found");
        }
        clientProductRepository.delete(clientProduct.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<ClientProductDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<ClientProduct> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<ClientProduct> page = clientProductRepository.findAll(spec, pageable);
        return page.map(clientProductMapper::toDto);
    }

    public List<ClientProductDTO> findAll() {
        return clientProductMapper.toDtos(clientProductRepository.findAll());
    }

    public List<ClientProductDTO> findAllByClientId(Integer clientId) {
        return clientProductMapper.toDtos(clientProductRepository.findAllByClientId(clientId));
    }
}
