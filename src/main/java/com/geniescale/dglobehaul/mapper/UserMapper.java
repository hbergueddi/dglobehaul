package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.UserDTO;
import com.geniescale.dglobehaul.model.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {
    UserDTO toDto(User entity);
    User toEntity(UserDTO dto);

    List<UserDTO> toDtos(List<User> entities);
}
