package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Driver;
import com.geniescale.dglobehaul.model.SeverityLevel;
import com.geniescale.dglobehaul.model.Status;
import com.geniescale.dglobehaul.model.Vehicle;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BreakdownDTO {
    private Integer id;
    private LocalDate reportedAt;
    private String description;
    private Status status;
    private SeverityLevel severity;
    private VehicleDTO vehicle;
    private DriverDTO driver;
}
