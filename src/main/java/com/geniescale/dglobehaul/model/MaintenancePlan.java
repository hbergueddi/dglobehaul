package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class MaintenancePlan extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private Integer periodicityDays;

    private Integer periodicityKm;

    @Column(nullable = false)
    @NotNull
    @PastOrPresent
    private LocalDate lastPerformedDate;

    private Integer lastMileagePerformed;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private InterventionType interventionType;

}
