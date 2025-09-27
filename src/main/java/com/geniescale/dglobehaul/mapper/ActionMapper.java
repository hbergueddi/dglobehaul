package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.ActionDTO;
import com.geniescale.dglobehaul.model.Action;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ActionMapper {
    ActionDTO toDto(Action entity);
    Action toEntity(ActionDTO dto);

    List<ActionDTO> toDtos(List<Action> entities);
}
