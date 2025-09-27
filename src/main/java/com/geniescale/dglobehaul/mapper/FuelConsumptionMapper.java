package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.FuelConsumptionDTO;
import com.geniescale.dglobehaul.model.FuelConsumption;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VehicleMapper.class, DriverMapper.class, FuelStationMapper.class, TripMapper.class})
public interface FuelConsumptionMapper {
    FuelConsumptionDTO toDto(FuelConsumption entity);
    FuelConsumption toEntity(FuelConsumptionDTO dto);

    List<FuelConsumptionDTO> toDtos(List<FuelConsumption> entities);
}
