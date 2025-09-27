package com.geniescale.dglobehaul.service;

import com.geniescale.dglobehaul.dto.DriverContractTypeDTO;
import com.geniescale.dglobehaul.mapper.DriverContractTypeMapper;
import com.geniescale.dglobehaul.model.DriverContractType;
import com.geniescale.dglobehaul.repository.DriverContractTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverContractTypeService {
    private final DriverContractTypeMapper driverContractTypeMapper;
    private final DriverContractTypeRepository driverContractTypeRepository;

    public DriverContractTypeService(DriverContractTypeMapper driverContractTypeMapper, DriverContractTypeRepository driverContractTypeRepository) {
        this.driverContractTypeRepository = driverContractTypeRepository;
        this.driverContractTypeMapper = driverContractTypeMapper;

    }

    public List<DriverContractTypeDTO> findAll() {
        List<DriverContractType> driverContractTypes = driverContractTypeRepository.findAll(); // <>
        return driverContractTypes.stream().map(driverContractTypeMapper::toDto).toList();
    }
}
