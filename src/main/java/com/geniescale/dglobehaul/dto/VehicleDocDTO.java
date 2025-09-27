package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.DocType;
import com.geniescale.dglobehaul.model.Vehicle;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDocDTO {

    private Integer id;
    private String documentNumber;
    private String description;
    private String comment;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private DocTypeDTO docTypeDTO;
    private VehicleDTO vehicleDTO;
    private String url;
}
