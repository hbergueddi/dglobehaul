package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Breakdown extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    @NotNull
    @PastOrPresent
    private LocalDate reportedAt;

    @Column(length = 1000)
    private String description;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Status status;

    @Enumerated(EnumType.STRING)
    private SeverityLevel severity;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Driver driver;
}
