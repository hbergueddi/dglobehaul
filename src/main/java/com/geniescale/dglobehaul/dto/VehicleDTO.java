package com.geniescale.dglobehaul.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDTO {
    private Integer id;
    private String licensePlate;
    private String brand;
    private String model;
    private Integer yearOfCirculation;
    private Double capacityKg;
    private Double capacityVolumeM3;
    private String engineNumber;
    private String chassisNumber;
    private String vin;
    private Boolean active;
    private StatusDTO statusDTO;
    private List<VehicleDocDTO> vehicleDocs;
    private VehicleTypeDTO vehicleTypeDTO;
}

