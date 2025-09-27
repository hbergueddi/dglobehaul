package com.geniescale.dglobehaul.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FuelStationDTO {
    private Integer id;
    private String label;
    private String contactName;
    private String contactEmail;
    private String contactPhone;
    private String address;
}
