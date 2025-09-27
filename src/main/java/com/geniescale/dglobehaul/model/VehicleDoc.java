package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class VehicleDoc extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(length = 30,nullable = false)
    @Size(min = 6, max = 30)
    @NotNull
    private String documentNumber;

    @Column(length = 100)
    @Size( max = 100)
    private String description;


    @Column(nullable = false,length = 200)
    @NotNull
    private String url;

    @Column(columnDefinition = "TEXT")
    private String comment;

    @Column(nullable = false)
    @NotNull
    @PastOrPresent
    private LocalDate issueDate;

    @Column(nullable = false)
    @NotNull
    @FutureOrPresent
    private LocalDate expiryDate;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private DocType docType;


}
