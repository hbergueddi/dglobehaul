package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.PermissionDTO;
import com.geniescale.dglobehaul.model.Permission;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ActionMapper.class, MenuMapper.class})
public interface PermissionMapper {
    PermissionDTO toDto(Permission entity);
    Permission toEntity(PermissionDTO dto);

    List<PermissionDTO> toDtos(List<Permission> entities);
}
