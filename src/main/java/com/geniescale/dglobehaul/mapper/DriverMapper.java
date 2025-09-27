package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.DriverDTO;
import com.geniescale.dglobehaul.model.Driver;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring",
        uses = {DriverContractTypeMapper.class, StatusMapper.class, DriverDocMapper.class})
public interface DriverMapper {

    @Mapping(target = "driverContractTypeDTO", source = "driverContractType")
    @Mapping(target = "statusDTO", source = "status")
    DriverDTO toDto(Driver entity);
    Driver toEntity(DriverDTO dto);

    List<DriverDTO> toDtos(List<Driver> entities);
}

