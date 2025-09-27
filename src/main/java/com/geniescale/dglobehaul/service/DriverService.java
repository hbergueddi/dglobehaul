package com.geniescale.dglobehaul.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.DriverDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.*;
import com.geniescale.dglobehaul.model.Driver;
import com.geniescale.dglobehaul.repository.DriverContractTypeRepository;
import com.geniescale.dglobehaul.repository.DriverRepository;
import com.geniescale.dglobehaul.repository.StatusRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
public class DriverService {
    private final DriverRepository driverRepository;
    private final DriverMapper driverMapper;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private StatusRepository statusRepository;
    private DriverContractTypeRepository driverContractTypeRepository;



    public DriverService(DriverRepository driverRepository, DriverMapper driverMapper, StatusRepository statusRepository, DriverContractTypeRepository driverContractTypeRepository) {
        this.driverRepository = driverRepository;
        this.driverMapper = driverMapper;
        this.statusRepository = statusRepository;
        this.driverContractTypeRepository = driverContractTypeRepository;
    }





    public DriverDTO save(DriverDTO driverDTO) throws JsonProcessingException {
        String driverDTOJson = objectMapper.writeValueAsString(driverDTO);
        log.info("DriverDTO complet: {}", driverDTOJson);
        Driver driver = driverMapper.toEntity(driverDTO);
        driver.setStatus(statusRepository.findById(driverDTO.getStatusDTO().getId()).get());
        driver.setDriverContractType(driverContractTypeRepository.findById(driverDTO.getDriverContractTypeDTO().getId()).get());
      //  String driverJson = objectMapper.writeValueAsString(driver);
       // log.info("Driver complet: {}", driverJson);
        Driver savedDriver = driverRepository.save(driver);

        DriverDTO driverDTOSave= driverMapper.toDto(savedDriver);
        driverDTOSave.setDriverContractTypeDTO(driverDTO.getDriverContractTypeDTO());
        driverDTOSave.setStatusDTO(driverDTO.getStatusDTO());
        return driverDTOSave;
    }

    public DriverDTO update(DriverDTO driverDTO) {

        Optional<Driver>  optionalDriver = driverRepository.findById(driverDTO.getId());
        if (!optionalDriver.isPresent()) {
            throw new EntityNotFoundException("Driver not found");
        }
        Driver driverToUpdate = driverMapper.toEntity(driverDTO);
        driverToUpdate.setStatus(statusRepository.findById(driverDTO.getStatusDTO().getId()).get());
        driverToUpdate.setDriverContractType(driverContractTypeRepository.findById(driverDTO.getDriverContractTypeDTO().getId()).get());
        DriverDTO driverDTOUpdate = driverMapper.toDto(driverRepository.save(driverToUpdate));
        driverDTOUpdate.setDriverContractTypeDTO(driverDTO.getDriverContractTypeDTO());
        driverDTOUpdate.setStatusDTO(driverDTO.getStatusDTO());
        return driverDTOUpdate;

    }

    @Transactional
    public ResponseMessage deleteDriver(Integer driverId) {

        Optional<Driver> driver = driverRepository.findById(driverId);
        if (!driver.isPresent()) {
            throw new EntityNotFoundException("Driver not found");
        }
        driverRepository.delete(driver.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }

    public DriverDTO getDriverDtoById(Integer driverId) {
        Optional<Driver> driver = driverRepository.findById(driverId);
        if (!driver.isPresent()) {
            throw new EntityNotFoundException("Driver not found");
        }

        return driverMapper.toDto(driver.get());
    }

    public Page<DriverDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Driver> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Driver> page = driverRepository.findAll(spec, pageable);
        return page.map(driverMapper::toDto);
    }

    public List<DriverDTO> findAll() {
        return driverMapper.toDtos(driverRepository.findAll());
    }

}

