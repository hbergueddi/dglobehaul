package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.DriverContractTypeDTO;
import com.geniescale.dglobehaul.model.DriverContractType;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DriverContractTypeMapper {
    DriverContractTypeDTO toDto(DriverContractType entity);
    DriverContractType toEntity(DriverContractTypeDTO dto);
}

