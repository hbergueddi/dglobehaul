package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.ClientDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.Client;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ContactPersonMapper.class, PaymentMethodMapper.class, StatusMapper.class})
public interface ClientMapper {
    ClientDTO toDto(Client entity);
    Client toEntity(ClientDTO dto);

    List<ClientDTO> toDtos(List<Client> entities);
}
