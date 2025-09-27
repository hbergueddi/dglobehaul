package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VehicleMapper.class, DriverMapper.class, StatusMapper.class})
public interface BreakdownMapper {
    BreakdownDTO toDto(Breakdown entity);
    Breakdown toEntity(BreakdownDTO dto);

    List<BreakdownDTO> toDtos(List<Breakdown> entities);
}
