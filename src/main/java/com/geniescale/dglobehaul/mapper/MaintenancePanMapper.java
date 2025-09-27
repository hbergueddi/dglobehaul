package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.MaintenancePlanDTO;
import com.geniescale.dglobehaul.model.MaintenancePlan;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {VehicleMapper.class, InterventionTypeMapper.class})
public interface MaintenancePanMapper {
    MaintenancePlanDTO toDto(MaintenancePlan entity);
    MaintenancePlan toEntity(MaintenancePlanDTO dto);
}
