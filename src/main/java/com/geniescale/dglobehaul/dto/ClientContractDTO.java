package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Client;
import com.geniescale.dglobehaul.model.PaymentMethod;

import lombok.*;

import java.time.LocalDate;
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClientContractDTO {
    private Integer id;
    private String contractNumber;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double totalAmount;
    private Integer paymentTermDays;
    private boolean active;
    private String description;
    private String url;
    private ClientDTO client;
    private PaymentMethodDTO paymentMode;
}
