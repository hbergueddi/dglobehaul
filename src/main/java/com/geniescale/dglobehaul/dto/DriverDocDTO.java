package com.geniescale.dglobehaul.dto;

import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DriverDocDTO {
    private Integer id;
    private String documentNumber;
    private String description;
    private String url;
    private String comment;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private DriverDTO driverDTO;
    private DocTypeDTO docTypeDTO;
}