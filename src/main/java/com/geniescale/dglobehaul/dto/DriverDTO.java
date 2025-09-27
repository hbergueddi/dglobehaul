package com.geniescale.dglobehaul.dto;

import lombok.*;

import java.util.List;


@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DriverDTO {
    private Integer id;

    private String nationalIdNumber;

    private String lastName;

    private String firstName;

    private String phone;

    private String email;

    private String address;

    private Boolean active;

    private DriverContractTypeDTO driverContractTypeDTO; ;

    private StatusDTO statusDTO;

    private List<DriverDocDTO> driverDocs;


}
