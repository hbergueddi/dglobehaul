package com.geniescale.dglobehaul.dto;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentMethodDTO {

    private Integer id;
    private String label;
    private String description;
}
