package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.*;


@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(nullable = false)
    @NotNull
    private Action action;

    @ManyToOne
    @JoinColumn(nullable = false)
    @NotNull
    private Menu menu;

    @ManyToOne
    @JoinColumn(nullable = false)
    @NotNull
    private Role role;

    @Column(nullable = false)
    private boolean granted = true;
}
