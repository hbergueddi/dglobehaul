package com.geniescale.dglobehaul.service;

import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.StatusDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.dto.StatusDTO;
import com.geniescale.dglobehaul.mapper.StatusMapper;
import com.geniescale.dglobehaul.mapper.StatusMapper;
import com.geniescale.dglobehaul.model.Status;
import com.geniescale.dglobehaul.model.Status;
import com.geniescale.dglobehaul.repository.StatusRepository;
import com.geniescale.dglobehaul.repository.StatusRepository;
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
public class StatusService {
    private final StatusRepository statusRepository;
    private final StatusMapper statusMapper;

    public StatusService(StatusRepository statusRepository, StatusMapper statusMapper) {
        this.statusMapper = statusMapper;
        this.statusRepository = statusRepository;
    }

    public StatusDTO save(StatusDTO statusDTO) {
        Status status = statusRepository.save(statusMapper.toEntity(statusDTO));
        return statusMapper.toDto(status);
    }

    public StatusDTO findById(Integer id) {
        Optional<Status> status = statusRepository.findById(id);
        if (!status.isPresent()) {
            throw new EntityNotFoundException("Status not found");
        }
        return statusMapper.toDto(status.get());
    }

    public StatusDTO update(StatusDTO statusDTO) {
        Optional<Status> status = statusRepository.findById(statusDTO.getId());
        if (!status.isPresent()) {
            throw new EntityNotFoundException("Status not found");
        }
        Status statusToUpdate = statusMapper.toEntity(statusDTO);
        return statusMapper.toDto(statusRepository.save(statusToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Status> status = statusRepository.findById(id);
        if (!status.isPresent()) {
            throw new EntityNotFoundException("Status not found");
        }
        statusRepository.delete(status.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<StatusDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Status> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Status> page = statusRepository.findAll(spec, pageable);
        return page.map(statusMapper::toDto);
    }

    public List<StatusDTO> findAll() {
        return statusMapper.toDtos(statusRepository.findAll());
    }

    public List<StatusDTO> findAllByCategory(Integer category) {
        return statusMapper.toDtos(statusRepository.findAllByCategory(category));
    }
}
