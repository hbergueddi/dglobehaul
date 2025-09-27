package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.StatusDTO;
import com.geniescale.dglobehaul.model.Status;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StatusMapper {
    StatusDTO toDto(Status entity);
    Status toEntity(StatusDTO dto);

    List<StatusDTO> toDtos(List<Status> entities);
}

