package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Client;
import com.geniescale.dglobehaul.model.ContactPerson;
import com.geniescale.dglobehaul.model.PaymentMethod;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClientDTO {
    private Integer id;
    private String name;
    private String ice;
    private Double creditLimit;
    private ContactPersonDTO contactPerson;
    private String email;
    private String phone;
    private String fax;
    private String billingAddress;
    private String deliveryAddress;
    private Integer paymentDueDays;
    private PaymentMethodDTO paymentMethod;



}
