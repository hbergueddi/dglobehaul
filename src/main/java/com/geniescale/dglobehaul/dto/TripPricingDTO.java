package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Client;
import com.geniescale.dglobehaul.model.Currency;
import com.geniescale.dglobehaul.model.Destination;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TripPricingDTO {
    private Integer id;
    private Double unitPrice;
    private Double additionalCharges;
    private Integer discount;
    private boolean active;
    private LocalDate startDate;
    private LocalDate endDate;
    private ClientDTO client;
    private DestinationDTO destination;
    private CurrencyDTO currency;

}
