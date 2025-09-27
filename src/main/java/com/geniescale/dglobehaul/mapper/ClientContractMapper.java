package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.ClientContractDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.ClientContract;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, PaymentMethodMapper.class})
public interface ClientContractMapper {
    ClientContractDTO toDto(ClientContract entity);
    ClientContract toEntity(ClientContractDTO dto);

    List<ClientContractDTO> toDtos(List<ClientContract> entities);
}
