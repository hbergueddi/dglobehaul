package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.dto.PaymentMethodDTO;
import com.geniescale.dglobehaul.model.DocType;
import com.geniescale.dglobehaul.model.PaymentMethod;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaymentMethodMapper {
    PaymentMethodDTO toDto(PaymentMethod entity);
    PaymentMethod toEntity(PaymentMethodDTO dto);

    List<PaymentMethodDTO> toDtos(List<PaymentMethod> entities);
}
