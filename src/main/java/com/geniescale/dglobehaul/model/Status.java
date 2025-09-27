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
public class Status extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(length = 30,nullable = false)
    @Size(min = 2, max = 30)
    @NotNull
    private String label;

    @Column(nullable = false)
    @NotNull
    private Integer category;

    @Column(length = 100,nullable = true)
    @Size(min = 2, max = 100)
    private String description;

    @Column(length = 30,nullable = true)
    @Size(min = 2, max = 30)
    private String color;

}
