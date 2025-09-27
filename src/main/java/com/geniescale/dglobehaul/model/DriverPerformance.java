package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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
public class DriverPerformance extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @PastOrPresent
    @Column(nullable = false)
    @NotNull
    private LocalDate evaluationDate;

    @Min(value = 0)
    @Max(value = 10)
    @NotNull
    private int safetyScore;

    @Min(value = 0)
    @Max(value = 10)
    @NotNull
    private int punctualityScore;

    @Min(value = 0)
    @Max(value = 10)
    @NotNull
    private int efficiencyScore;

    @Column(columnDefinition = "TEXT")
    private String comments;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Driver driver;


}
