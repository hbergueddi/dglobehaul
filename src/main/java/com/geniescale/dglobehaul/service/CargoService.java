package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.CargoDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.CargoMapper;
import com.geniescale.dglobehaul.model.Cargo;
import com.geniescale.dglobehaul.repository.CargoRepository;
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
public class CargoService {
    private final CargoRepository cargoRepository;
    private final CargoMapper cargoMapper;

    public CargoService(CargoRepository cargoRepository, CargoMapper cargoMapper) {
        this.cargoMapper = cargoMapper;
        this.cargoRepository = cargoRepository;
    }

    public CargoDTO save(CargoDTO cargoDTO) {
        Cargo cargo = cargoRepository.save(cargoMapper.toEntity(cargoDTO));
        return cargoMapper.toDto(cargo);
    }

    public CargoDTO findById(Integer id) {
        Optional<Cargo> cargo = cargoRepository.findById(id);
        if (!cargo.isPresent()) {
            throw new EntityNotFoundException("Cargo not found");
        }
        return cargoMapper.toDto(cargo.get());
    }

    public CargoDTO update(CargoDTO cargoDTO) {
        Optional<Cargo> cargo = cargoRepository.findById(cargoDTO.getId());
        if (!cargo.isPresent()) {
            throw new EntityNotFoundException("Cargo not found");
        }
        Cargo cargoToUpdate = cargoMapper.toEntity(cargoDTO);
        return cargoMapper.toDto(cargoRepository.save(cargoToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Cargo> cargo = cargoRepository.findById(id);
        if (!cargo.isPresent()) {
            throw new EntityNotFoundException("Cargo not found");
        }
        cargoRepository.delete(cargo.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<CargoDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Cargo> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Cargo> page = cargoRepository.findAll(spec, pageable);
        return page.map(cargoMapper::toDto);
    }

    public List<CargoDTO> findAll() {
        return cargoMapper.toDtos(cargoRepository.findAll());
    }
}
