package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.dto.FuelStationDTO;
import com.geniescale.dglobehaul.model.DocType;
import com.geniescale.dglobehaul.model.FuelStation;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FuelStationMapper {
    FuelStationDTO toDto(FuelStation entity);
    FuelStation toEntity(FuelStationDTO dto);

    List<FuelStationDTO> toDtos(List<FuelStation> entities);
}
