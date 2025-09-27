package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.TripSegment;
import com.geniescale.dglobehaul.model.Vehicle;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class TripDTO {
    private Integer id;
    private String reference;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime  plannedArrival;
    private VehicleDTO vehicle;
    private List<TripSegmentDTO> tripSegments;
}
