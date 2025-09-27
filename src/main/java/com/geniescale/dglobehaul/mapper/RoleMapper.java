package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.RoleDTO;
import com.geniescale.dglobehaul.model.Role;
import org.mapstruct.Mapper;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring", uses = {PermissionMapper.class})
public interface RoleMapper {
    RoleDTO toDto(Role entity);
    Role toEntity(RoleDTO dto);

    List<RoleDTO> toDtos(List<Role> entities);

}
