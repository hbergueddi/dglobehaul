package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

@EntityListeners(AuditingEntityListener.class)
public class Product extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column( length = 50,nullable = false)
    @Size(min = 2, max = 50)
    @NotNull
    private String label;

    @Column(length = 50,nullable = false)
    @Size(min = 2, max = 50)
    @NotNull
    private String reference;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Unit unit;


}
