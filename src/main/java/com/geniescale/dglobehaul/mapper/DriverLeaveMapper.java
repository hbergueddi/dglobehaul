package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.DriverLeaveDTO;
import com.geniescale.dglobehaul.model.DriverLeave;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DriverLeaveMapper {
    DriverLeaveDTO toDto(DriverLeave entity);
    DriverLeave toEntity(DriverLeaveDTO dto);
    List<DriverLeaveDTO> toDtos(List<DriverLeave> entities);
}
