package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class FuelConsumption extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    @NotNull
    private LocalDateTime refuelDate;

    @Column(nullable = false)
    @NotNull
    private double quantityLiters;

    @Column(nullable = false)
    @NotNull
    private double pricePerLiter;

    @Column(nullable = false)
    @NotNull
    private double totalCost;

    @Column(nullable = false,length = 200)
    @NotNull
    private String url;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Trip trip;
    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Driver driver;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private FuelStation fuelStation;

}
