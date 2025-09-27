package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Vehicle extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 30,nullable = false)
    @Size(min = 10, max = 30)
    @NotNull
    private String licensePlate;

    @Column(length = 20,nullable = false)
    @Size(min = 2, max = 20)
    @NotNull
    private String brand;

    @Column(length = 30,nullable = true)
    @Size(min = 2, max = 30)
    private String model;

    @Column(nullable = true)
    @Min(value = 1000)
    @Max(value = 9999)
    private Integer yearOfCirculation;

    private Double capacityKg;

    private Double capacityVolumeM3;

    @Column(length = 50,nullable = true)
    @Size(min = 2, max = 50)
    private String engineNumber;

    @Column(length = 90,nullable = true)
    @Size(min = 2, max = 90)
    private String chassisNumber;

    private String vin;

    @Column(nullable = false)
    @NotNull
    private Boolean active;

    @OneToMany(mappedBy = "vehicle")
    private List<VehicleDoc> vehicleDocs;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Status status;

    @ManyToOne
    @JoinColumn
    private VehicleType vehicleType;

    @OneToMany(mappedBy = "vehicle")
    private List<VehicleMileageLog>  vehicleMileageLogs;

    @OneToMany(mappedBy = "vehicle")
    private List<MaintenancePlan> maintenancePlans;






}
