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
public class TripDocument extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 80,nullable = false)
    @Size(min = 2, max = 80)
    @NotNull
    private String description;

    @Column(length = 80)
    @Size(min = 2, max = 80)
    private String value1;

    @Column(length = 80)
    @Size(min = 2, max = 80)
    private String value2;

    @Column(length = 200,nullable = false)
    @Size(min = 2, max = 200)
    @NotNull
    private String url;

    @ManyToOne
    private TripSegment tripSegment;

    @ManyToOne
    private TripDocField TripDocField ;

    @ManyToOne
    private DocType DocType ;

}
