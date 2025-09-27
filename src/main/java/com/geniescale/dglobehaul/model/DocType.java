package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class DocType extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(length = 80,nullable = false)
    @Size(min = 2, max = 80)
    @NotNull
    private String label;

    @Column(length = 100)
    @Size(max = 100)
    private String description;

    @Column(nullable = false)
    @NotNull
    @Min(value = 1)
    @Max(value = 10)
    private Integer type; // 1 = Driver, 2 = vehicle , 3 = Trip
}
