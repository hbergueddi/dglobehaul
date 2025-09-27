package com.geniescale.dglobehaul.dto;

import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DriverLeaveDTO {

    private Integer id;
    private LocalDate startDate;
    private LocalDate endDate;
    private DriverDTO driver;
}
