package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.VehicleMileageLogDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.VehicleMileageLog;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {VehicleMapper.class})
public interface VehicleMileageLogMapper {
    VehicleMileageLogDTO toDto(VehicleMileageLog entity);
    VehicleMileageLog toEntity(VehicleMileageLogDTO dto);
}
