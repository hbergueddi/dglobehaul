package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.MenuDTO;
import com.geniescale.dglobehaul.model.Menu;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MenuMapper {
    MenuDTO toDto(Menu entity);
    Menu toEntity(MenuDTO dto);

    List<MenuDTO> toDtos(List<Menu> entities);
}
