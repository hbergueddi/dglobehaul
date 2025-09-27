package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.MaintenanceInterventionDTO;
import com.geniescale.dglobehaul.dto.MaintenancePlanDTO;
import com.geniescale.dglobehaul.model.MaintenanceIntervention;
import com.geniescale.dglobehaul.model.MaintenancePlan;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {VehicleMapper.class, InterventionTypeMapper.class,BreakdownMapper.class})
public interface MaintenanceInterventionMapper {
    MaintenanceInterventionDTO toDto(MaintenanceIntervention entity);
    MaintenanceIntervention toEntity(MaintenanceInterventionDTO dto);
}
