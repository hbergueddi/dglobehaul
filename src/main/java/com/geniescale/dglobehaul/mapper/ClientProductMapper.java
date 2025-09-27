package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.ClientProductDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.ClientContract;
import com.geniescale.dglobehaul.model.ClientProduct;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, ProductMapper.class})
public interface ClientProductMapper {
    ClientProductDTO toDto(ClientProduct entity);
    ClientProduct toEntity(ClientProductDTO dto);
    List<ClientProductDTO> toDtos(List<ClientProduct> entities);
}
